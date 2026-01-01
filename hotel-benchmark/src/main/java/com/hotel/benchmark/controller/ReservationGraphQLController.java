package com.hotel.benchmark.controller;

import com.hotel.benchmark.model.Reservation;
import com.hotel.benchmark.service.HotelService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class ReservationGraphQLController {

    private final HotelService hotelService;

    @QueryMapping
    public Reservation reservation(@Argument Long id) {
        return hotelService.getReservation(id);
    }

    @QueryMapping
    public List<Reservation> reservations() {
        return hotelService.getAllReservations();
    }

    @MutationMapping
    public Reservation createReservation(@Argument ReservationInput reservation, @Argument Long clientId, @Argument Long chambreId) {
        Reservation res = Reservation.builder()
                .dateDebut(reservation.getDateDebut())
                .dateFin(reservation.getDateFin())
                .preferences(reservation.getPreferences())
                .build();
        return hotelService.createReservation(res, clientId, chambreId);
    }

    @MutationMapping
    public Reservation updateReservation(@Argument Long id, @Argument ReservationInput reservation, @Argument Long clientId, @Argument Long chambreId) {
        Reservation res = Reservation.builder()
                .dateDebut(reservation.getDateDebut())
                .dateFin(reservation.getDateFin())
                .preferences(reservation.getPreferences())
                .build();
        return hotelService.updateReservation(id, res, clientId, chambreId);
    }

    @MutationMapping
    public Boolean deleteReservation(@Argument Long id) {
        hotelService.deleteReservation(id);
        return true;
    }

    @Data
    static class ReservationInput {
        private String dateDebut;
        private String dateFin;
        private String preferences;
    }
}
