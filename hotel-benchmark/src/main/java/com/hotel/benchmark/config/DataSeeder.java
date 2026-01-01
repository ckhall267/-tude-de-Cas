package com.hotel.benchmark.config;

import com.hotel.benchmark.model.Chambre;
import com.hotel.benchmark.model.Client;
import com.hotel.benchmark.repository.ChambreRepository;
import com.hotel.benchmark.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.stream.IntStream;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final ClientRepository clientRepository;
    private final ChambreRepository chambreRepository;

    @Override
    public void run(String... args) throws Exception {
        if (clientRepository.count() == 0) {
            IntStream.rangeClosed(1, 20).forEach(i -> {
                Client client = Client.builder()
                        .nom("Nom" + i)
                        .prenom("Prenom" + i)
                        .email("client" + i + "@example.com")
                        .telephone("012345678" + i)
                        .build();
                clientRepository.save(client);
            });
            System.out.println("Seeded 20 clients.");
        }

        if (chambreRepository.count() == 0) {
            IntStream.rangeClosed(1, 50).forEach(i -> {
                Chambre chambre = Chambre.builder()
                        .type(i % 2 == 0 ? "Double" : "Simple")
                        .prix(100.0 + (i * 10))
                        .disponible(true)
                        .build();
                chambreRepository.save(chambre);
            });
            System.out.println("Seeded 50 rooms.");
        }
    }
}
