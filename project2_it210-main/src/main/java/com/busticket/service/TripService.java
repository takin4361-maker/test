package com.busticket.service;

import com.busticket.entity.Seat;
import com.busticket.entity.Trip;
import com.busticket.repository.SeatRepository;
import com.busticket.repository.TripRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class TripService {

    @Autowired
    private TripRepository tripRepository;

    @Autowired
    private SeatRepository seatRepository;

    @Transactional
    public void createTripAndGenerateSeats(Trip trip) {
        Trip savedTrip = tripRepository.save(trip);

        int totalSeats = savedTrip.getBus().getTotalSeats();
        List<Seat> seats = new ArrayList<>();

        for (int i = 1; i <= totalSeats; i++) {
            Seat seat = new Seat();
            seat.setTrip(savedTrip);
            seat.setSeatName("Ghế " + i);
            seat.setStatus("AVAILABLE");
            seats.add(seat);
        }

        seatRepository.saveAll(seats);
    }

    @Transactional
    public void deleteTrip(Integer tripId) {
        tripRepository.deleteById(tripId);
    }
}
