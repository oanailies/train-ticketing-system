package com.train.ticket_service.application.service;

import com.train.ticket_service.application.dto.*;
import com.train.ticket_service.domain.model.ScheduleStop;
import com.train.ticket_service.domain.model.Station;
import com.train.ticket_service.domain.model.Train;
import com.train.ticket_service.domain.repository.ScheduleStopRepository;
import com.train.ticket_service.domain.repository.StationRepository;
import com.train.ticket_service.domain.repository.TrainRepository;
import com.train.ticket_service.infrastructure.client.BookingClient;
import com.train.ticket_service.infrastructure.client.BookingResponse;
import com.train.ticket_service.infrastructure.client.DelayNotificationRequest;
import com.train.ticket_service.infrastructure.client.NotificationClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class TicketService {

    private final TrainRepository trainRepository;
    private final StationRepository stationRepository;
    private final ScheduleStopRepository scheduleStopRepository;
    private final BookingClient bookingClient;
    private final NotificationClient notificationClient;

    public Train addTrain(TrainRequest request) {
        if (trainRepository.existsByTrainNumber(request.getTrainNumber())) {
            throw new IllegalStateException("Train number already exists.");
        }

        Train train = Train.builder()
                .trainNumber(request.getTrainNumber())
                .capacity(request.getCapacity())
                .delayed(false)
                .delayMinutes(0)
                .build();

        return trainRepository.save(train);
    }

    public List<Train> getAllTrains() {
        return trainRepository.findAll();
    }

    public Train updateTrain(Long trainId, TrainRequest request) {
        Train train = getTrainOrThrow(trainId);

        train.setTrainNumber(request.getTrainNumber());
        train.setCapacity(request.getCapacity());

        return trainRepository.save(train);
    }

    public void deleteTrain(Long trainId) {
        getTrainOrThrow(trainId);
        scheduleStopRepository.deleteByTrainId(trainId);
        trainRepository.deleteById(trainId);
    }

    public Station addStation(StationRequest request) {
        if (stationRepository.existsByNameIgnoreCase(request.getName())) {
            throw new IllegalStateException("Station already exists.");
        }

        Station station = Station.builder()
                .name(request.getName())
                .build();

        return stationRepository.save(station);
    }

    public List<Station> getAllStations() {
        return stationRepository.findAll();
    }

    public List<ScheduleStop> addOrReplaceRoute(RouteRequest request) {
        Train train = getTrainOrThrow(request.getTrainId());

        scheduleStopRepository.deleteByTrainId(train.getId());

        List<ScheduleStop> stops = request.getStops()
                .stream()
                .sorted(Comparator.comparing(ScheduleStopRequest::getStopOrder))
                .map(stopRequest -> {
                    createStationIfMissing(stopRequest.getStationName());

                    return ScheduleStop.builder()
                            .trainId(train.getId())
                            .trainNumber(train.getTrainNumber())
                            .stationName(stopRequest.getStationName())
                            .stopOrder(stopRequest.getStopOrder())
                            .arrivalTime(stopRequest.getArrivalTime())
                            .departureTime(stopRequest.getDepartureTime())
                            .build();
                })
                .toList();

        return scheduleStopRepository.saveAll(stops);
    }

    public List<ScheduleStop> getRouteForTrain(Long trainId) {
        getTrainOrThrow(trainId);
        return scheduleStopRepository.findByTrainIdOrderByStopOrderAsc(trainId);
    }

    public List<RouteSearchResponse> searchRoutes(String from, String to) {
        List<RouteSearchResponse> results = new ArrayList<>();

        results.addAll(findDirectRoutes(from, to));
        results.addAll(findRoutesWithOneChange(from, to));

        if (results.isEmpty()) {
            return List.of(
                    RouteSearchResponse.builder()
                            .type("NO_ROUTE")
                            .trains(List.of())
                            .stations(List.of(from, to))
                            .departureTime(null)
                            .arrivalTime(null)
                            .message("No route found between " + from + " and " + to + ".")
                            .build()
            );
        }

        return results;
    }

    public Train reportDelay(Long trainId, DelayRequest request) {
        Train train = getTrainOrThrow(trainId);

        train.setDelayed(true);
        train.setDelayMinutes(request.getDelayMinutes());

        Train savedTrain = trainRepository.save(train);

        List<BookingResponse> bookings = bookingClient.getBookingsByTrain(trainId);

        List<String> customerEmails = bookings.stream()
                .map(BookingResponse::getCustomerEmail)
                .filter(Objects::nonNull)
                .distinct()
                .toList();

        if (!customerEmails.isEmpty()) {
            notificationClient.sendDelayNotification(
                    DelayNotificationRequest.builder()
                            .trainNumber(savedTrain.getTrainNumber())
                            .delayMinutes(savedTrain.getDelayMinutes())
                            .customerEmails(customerEmails)
                            .build()
            );
        }

        return savedTrain;
    }

    private List<RouteSearchResponse> findDirectRoutes(String from, String to) {
        List<RouteSearchResponse> directRoutes = new ArrayList<>();

        List<Train> trains = trainRepository.findAll();

        for (Train train : trains) {
            List<ScheduleStop> stops =
                    scheduleStopRepository.findByTrainIdOrderByStopOrderAsc(train.getId());

            Optional<ScheduleStop> fromStop = stops.stream()
                    .filter(stop -> stop.getStationName().equalsIgnoreCase(from))
                    .findFirst();

            Optional<ScheduleStop> toStop = stops.stream()
                    .filter(stop -> stop.getStationName().equalsIgnoreCase(to))
                    .findFirst();

            if (fromStop.isPresent()
                    && toStop.isPresent()
                    && fromStop.get().getStopOrder() < toStop.get().getStopOrder()) {

                directRoutes.add(
                        RouteSearchResponse.builder()
                                .type("DIRECT")
                                .trains(List.of(train.getTrainNumber()))
                                .stations(getStationNamesBetweenStops(
                                        stops,
                                        fromStop.get().getStopOrder(),
                                        toStop.get().getStopOrder()
                                ))
                                .departureTime(fromStop.get().getDepartureTime())
                                .arrivalTime(toStop.get().getArrivalTime())
                                .message("Direct route found.")
                                .build()
                );
            }
        }

        return directRoutes;
    }

    private List<RouteSearchResponse> findRoutesWithOneChange(String from, String to) {
        List<RouteSearchResponse> results = new ArrayList<>();

        List<Train> trains = trainRepository.findAll();

        for (Train firstTrain : trains) {
            List<ScheduleStop> firstStops =
                    scheduleStopRepository.findByTrainIdOrderByStopOrderAsc(firstTrain.getId());

            Optional<ScheduleStop> fromStop = firstStops.stream()
                    .filter(stop -> stop.getStationName().equalsIgnoreCase(from))
                    .findFirst();

            if (fromStop.isEmpty()) {
                continue;
            }

            List<ScheduleStop> possibleChangeStops = firstStops.stream()
                    .filter(stop -> stop.getStopOrder() > fromStop.get().getStopOrder())
                    .toList();

            for (ScheduleStop changeStop : possibleChangeStops) {
                for (Train secondTrain : trains) {
                    if (secondTrain.getId().equals(firstTrain.getId())) {
                        continue;
                    }

                    List<ScheduleStop> secondStops =
                            scheduleStopRepository.findByTrainIdOrderByStopOrderAsc(secondTrain.getId());

                    Optional<ScheduleStop> changeOnSecondTrain = secondStops.stream()
                            .filter(stop -> stop.getStationName().equalsIgnoreCase(changeStop.getStationName()))
                            .findFirst();

                    Optional<ScheduleStop> toStop = secondStops.stream()
                            .filter(stop -> stop.getStationName().equalsIgnoreCase(to))
                            .findFirst();

                    if (changeOnSecondTrain.isPresent()
                            && toStop.isPresent()
                            && changeOnSecondTrain.get().getStopOrder() < toStop.get().getStopOrder()) {

                        results.add(
                                RouteSearchResponse.builder()
                                        .type("CHANGEOVER")
                                        .trains(List.of(
                                                firstTrain.getTrainNumber(),
                                                secondTrain.getTrainNumber()
                                        ))
                                        .stations(List.of(
                                                from,
                                                changeStop.getStationName(),
                                                to
                                        ))
                                        .departureTime(fromStop.get().getDepartureTime())
                                        .arrivalTime(toStop.get().getArrivalTime())
                                        .message("Route found with one train change.")
                                        .build()
                        );
                    }
                }
            }
        }

        return results;
    }

    private List<String> getStationNamesBetweenStops(
            List<ScheduleStop> stops,
            Integer fromOrder,
            Integer toOrder
    ) {
        return stops.stream()
                .filter(stop -> stop.getStopOrder() >= fromOrder && stop.getStopOrder() <= toOrder)
                .sorted(Comparator.comparing(ScheduleStop::getStopOrder))
                .map(ScheduleStop::getStationName)
                .toList();
    }

    private Train getTrainOrThrow(Long trainId) {
        return trainRepository.findById(trainId)
                .orElseThrow(() -> new IllegalStateException("Train not found."));
    }

    private void createStationIfMissing(String stationName) {
        if (!stationRepository.existsByNameIgnoreCase(stationName)) {
            stationRepository.save(
                    Station.builder()
                            .name(stationName)
                            .build()
            );
        }
    }
}