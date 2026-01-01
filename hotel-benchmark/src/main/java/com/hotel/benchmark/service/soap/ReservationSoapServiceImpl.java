package com.hotel.benchmark.service.soap;

import com.hotel.benchmark.model.Reservation;
import com.hotel.benchmark.service.HotelService;
import jakarta.jws.WebService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@WebService(endpointInterface = "com.hotel.benchmark.service.soap.ReservationSoapService")
@RequiredArgsConstructor
public class ReservationSoapServiceImpl implements ReservationSoapService {

    private final HotelService hotelService;

    @Override
    public Reservation createReservation(Reservation reservation, Long clientId, Long chambreId) {
        return hotelService.createReservation(reservation, clientId, chambreId);
    }

    @Override
    public Reservation getReservation(Long id) {
        return hotelService.getReservation(id);
    }

    @Override
    public List<Reservation> getAllReservations() {
        return hotelService.getAllReservations();
    }

    @Override
    public Reservation updateReservation(Long id, Reservation reservation, Long clientId, Long chambreId) {
        return hotelService.updateReservation(id, reservation, clientId, chambreId);
    }

    @Override
    public void deleteReservation(Long id) {
        hotelService.deleteReservation(id);
    }
}
