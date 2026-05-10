package com.train.ticket_service.infrastructure.web;

import com.train.ticket_service.application.dto.*;
import com.train.ticket_service.application.service.TicketService;
import com.train.ticket_service.domain.model.ScheduleStop;
import com.train.ticket_service.domain.model.Station;
import com.train.ticket_service.domain.model.Train;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class TicketController {

    private final TicketService ticketService;

    @PostMapping("/trains")
    public Train addTrain(@Valid @RequestBody TrainRequest request) {
        return ticketService.addTrain(request);
    }

    @GetMapping("/trains")
    public List<Train> getAllTrains() {
        return ticketService.getAllTrains();
    }

    @PutMapping("/trains/{trainId}")
    public Train updateTrain(
            @PathVariable Long trainId,
            @Valid @RequestBody TrainRequest request
    ) {
        return ticketService.updateTrain(trainId, request);
    }

    @DeleteMapping("/trains/{trainId}")
    public void deleteTrain(@PathVariable Long trainId) {
        ticketService.deleteTrain(trainId);
    }

    @PostMapping("/stations")
    public Station addStation(@Valid @RequestBody StationRequest request) {
        return ticketService.addStation(request);
    }

    @GetMapping("/stations")
    public List<Station> getAllStations() {
        return ticketService.getAllStations();
    }

    @PostMapping("/routes")
    public List<ScheduleStop> addOrReplaceRoute(
            @Valid @RequestBody RouteRequest request
    ) {
        return ticketService.addOrReplaceRoute(request);
    }

    @GetMapping("/routes/train/{trainId}")
    public List<ScheduleStop> getRouteForTrain(@PathVariable Long trainId) {
        return ticketService.getRouteForTrain(trainId);
    }

    @GetMapping("/routes/search")
    public List<RouteSearchResponse> searchRoutes(
            @RequestParam String from,
            @RequestParam String to
    ) {
        return ticketService.searchRoutes(from, to);
    }

    @PostMapping("/trains/{trainId}/delay")
    public Train reportDelay(
            @PathVariable Long trainId,
            @Valid @RequestBody DelayRequest request
    ) {
        return ticketService.reportDelay(trainId, request);
    }
}