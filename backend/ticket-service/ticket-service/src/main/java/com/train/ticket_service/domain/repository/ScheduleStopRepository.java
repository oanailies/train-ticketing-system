package com.train.ticket_service.domain.repository;

import com.train.ticket_service.domain.model.ScheduleStop;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScheduleStopRepository extends JpaRepository<ScheduleStop, Long> {

    List<ScheduleStop> findByTrainIdOrderByStopOrderAsc(Long trainId);

    List<ScheduleStop> findByStationNameIgnoreCase(String stationName);

    void deleteByTrainId(Long trainId);
}