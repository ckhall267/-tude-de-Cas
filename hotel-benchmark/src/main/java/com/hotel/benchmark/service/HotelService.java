package com.hotel.benchmark.service;

import com.hotel.benchmark.model.Chambre;
import com.hotel.benchmark.model.Client;
import com.hotel.benchmark.model.Reservation;
import com.hotel.benchmark.repository.ChambreRepository;
import com.hotel.benchmark.repository.ClientRepository;
import com.hotel.benchmark.repository.ReservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HotelService {

    private final ReservationRepository reservationRepository;
    private final ClientRepository clientRepository;
    private final ChambreRepository chambreRepository;

    @Transactional
    public Reservation createReservation(Reservation reservation, Long clientId, Long chambreId) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client not found"));
        Chambre chambre = chambreRepository.findById(chambreId)
                .orElseThrow(() -> new RuntimeException("Chambre not found"));

        reservation.setClient(client);
        reservation.setChambre(chambre);
        return reservationRepository.save(reservation);
    }

    public Reservation getReservation(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));
    }

    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    @Transactional
    public Reservation updateReservation(Long id, Reservation updatedReservation, Long clientId, Long chambreId) {
        Reservation existing = getReservation(id);

        if (clientId != null) {
            Client client = clientRepository.findById(clientId)
                    .orElseThrow(() -> new RuntimeException("Client not found"));
            existing.setClient(client);
        }
        if (chambreId != null) {
            Chambre chambre = chambreRepository.findById(chambreId)
                    .orElseThrow(() -> new RuntimeException("Chambre not found"));
            existing.setChambre(chambre);
        }
        if (updatedReservation.getDateDebut() != null)
            existing.setDateDebut(updatedReservation.getDateDebut());
        if (updatedReservation.getDateFin() != null)
            existing.setDateFin(updatedReservation.getDateFin());
        if (updatedReservation.getPreferences() != null)
            existing.setPreferences(updatedReservation.getPreferences());

        return reservationRepository.save(existing);
    }

    @Transactional
    public void deleteReservation(Long id) {
        reservationRepository.deleteById(id);
    }

    // Helper methods for seeding or other protocols
    public Client createClient(Client client) {
        return clientRepository.save(client);
    }

    public Chambre createChambre(Chambre chambre) {
        return chambreRepository.save(chambre);
    }
}
