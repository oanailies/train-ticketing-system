package com.train.booking_service.domain.repository;

import com.train.booking_service.domain.model.Booking;
import com.train.booking_service.domain.model.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByTrainId(Long trainId);

    List<Booking> findByTrainIdAndStatus(Long trainId, BookingStatus status);
}