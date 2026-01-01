package com.hotel.benchmark.service.grpc;

import com.hotel.benchmark.grpc.*;
import com.hotel.benchmark.model.Reservation;
import com.hotel.benchmark.service.HotelService;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import net.devh.boot.grpc.server.service.GrpcService;

import java.util.List;
import java.util.stream.Collectors;

@GrpcService
@RequiredArgsConstructor
public class ReservationGrpcServiceImpl extends ReservationServiceGrpc.ReservationServiceImplBase {

    private final HotelService hotelService;

    @Override
    public void createReservation(CreateReservationRequest request,
            StreamObserver<ReservationResponse> responseObserver) {
        Reservation reservation = Reservation.builder()
                .dateDebut(request.getDateDebut())
                .dateFin(request.getDateFin())
                .preferences(request.getPreferences())
                .build();

        Reservation saved = hotelService.createReservation(reservation, request.getClientId(), request.getChambreId());
        responseObserver.onNext(mapToResponse(saved));
        responseObserver.onCompleted();
    }

    @Override
    public void getReservation(GetReservationRequest request, StreamObserver<ReservationResponse> responseObserver) {
        Reservation reservation = hotelService.getReservation(request.getId());
        responseObserver.onNext(mapToResponse(reservation));
        responseObserver.onCompleted();
    }

    @Override
    public void getAllReservations(Empty request, StreamObserver<ReservationListResponse> responseObserver) {
        List<Reservation> reservations = hotelService.getAllReservations();
        List<ReservationResponse> responseList = reservations.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());

        responseObserver.onNext(ReservationListResponse.newBuilder().addAllReservations(responseList).build());
        responseObserver.onCompleted();
    }

    @Override
    public void updateReservation(UpdateReservationRequest request,
            StreamObserver<ReservationResponse> responseObserver) {
        Reservation reservation = Reservation.builder()
                .dateDebut(request.getDateDebut())
                .dateFin(request.getDateFin())
                .preferences(request.getPreferences())
                .build();

        Reservation updated = hotelService.updateReservation(
                request.getId(),
                reservation,
                request.getClientId() == 0 ? null : request.getClientId(),
                request.getChambreId() == 0 ? null : request.getChambreId());
        responseObserver.onNext(mapToResponse(updated));
        responseObserver.onCompleted();
    }

    @Override
    public void deleteReservation(DeleteReservationRequest request, StreamObserver<Empty> responseObserver) {
        hotelService.deleteReservation(request.getId());
        responseObserver.onNext(Empty.newBuilder().build());
        responseObserver.onCompleted();
    }

    private ReservationResponse mapToResponse(Reservation reservation) {
        return ReservationResponse.newBuilder()
                .setId(reservation.getId())
                .setClient(ClientResponse.newBuilder()
                        .setId(reservation.getClient().getId())
                        .setNom(reservation.getClient().getNom())
                        .setPrenom(reservation.getClient().getPrenom())
                        .setEmail(reservation.getClient().getEmail())
                        .setTelephone(reservation.getClient().getTelephone())
                        .build())
                .setChambre(ChambreResponse.newBuilder()
                        .setId(reservation.getChambre().getId())
                        .setType(reservation.getChambre().getType())
                        .setPrix(reservation.getChambre().getPrix())
                        .setDisponible(reservation.getChambre().isDisponible())
                        .build())
                .setDateDebut(reservation.getDateDebut())
                .setDateFin(reservation.getDateFin())
                .setPreferences(reservation.getPreferences())
                .build();
    }
}
