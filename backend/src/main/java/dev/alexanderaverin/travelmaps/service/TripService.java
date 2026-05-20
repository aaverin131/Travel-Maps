package dev.alexanderaverin.travelmaps.service;

import dev.alexanderaverin.travelmaps.dto.CreateTripRequest;
import dev.alexanderaverin.travelmaps.dto.TripDto;
import dev.alexanderaverin.travelmaps.model.Trip;
import dev.alexanderaverin.travelmaps.repository.TripRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Transactional
public class TripService {

    private final TripRepository tripRepository;

    public TripService(TripRepository tripRepository) {
        this.tripRepository = tripRepository;
    }

    public TripDto create(CreateTripRequest req) {
        Trip trip = new Trip(
                req.name(),
                req.originLat(),
                req.originLng(),
                req.destLat(),
                req.destLng()
        );
        Trip saved = tripRepository.save(trip);
        return TripDto.from(saved);
    }

    @Transactional(readOnly = true)
    public List<TripDto> findAll() {
        return tripRepository.findAll().stream()
                .map(TripDto::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public Optional<TripDto> findById(UUID id) {
        return tripRepository.findById(id).map(TripDto::from);
    }
}
