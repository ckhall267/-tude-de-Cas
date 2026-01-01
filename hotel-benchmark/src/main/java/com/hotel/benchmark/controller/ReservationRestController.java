package com.hotel.benchmark.controller;

import com.hotel.benchmark.model.Reservation;
import com.hotel.benchmark.service.HotelService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationRestController {

    private final HotelService hotelService;

    @PostMapping
    public ResponseEntity<Reservation> createReservation(@RequestBody ReservationRequest request) {
        Reservation reservation = Reservation.builder()
                .dateDebut(request.getDateDebut())
                .dateFin(request.getDateFin())
                .preferences(request.getPreferences())
                .build();
        return ResponseEntity
                .ok(hotelService.createReservation(reservation, request.getClientId(), request.getChambreId()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reservation> getReservation(@PathVariable Long id) {
        return ResponseEntity.ok(hotelService.getReservation(id));
    }

    @GetMapping
    public ResponseEntity<List<Reservation>> getAllReservations() {
        return ResponseEntity.ok(hotelService.getAllReservations());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Reservation> updateReservation(@PathVariable Long id,
            @RequestBody ReservationRequest request) {
        Reservation reservationUpdates = Reservation.builder()
                .dateDebut(request.getDateDebut())
                .dateFin(request.getDateFin())
                .preferences(request.getPreferences())
                .build();
        return ResponseEntity.ok(
                hotelService.updateReservation(id, reservationUpdates, request.getClientId(), request.getChambreId()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReservation(@PathVariable Long id) {
        hotelService.deleteReservation(id);
        return ResponseEntity.noContent().build();
    }

    @Data
    static class ReservationRequest {
        private Long clientId;
        private Long chambreId;
        private String dateDebut;
        private String dateFin;
        private String preferences;
    }
}
