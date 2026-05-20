package dev.alexanderaverin.travelmaps.api;

import dev.alexanderaverin.travelmaps.dto.CreateTripRequest;
import dev.alexanderaverin.travelmaps.dto.PlanTripRequest;
import dev.alexanderaverin.travelmaps.dto.SegmentDto;
import dev.alexanderaverin.travelmaps.dto.TripDto;
import dev.alexanderaverin.travelmaps.service.RoutingService;
import dev.alexanderaverin.travelmaps.service.TripService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class TripController {

    private final TripService tripService;
    private final RoutingService routingService;

    public TripController(TripService tripService, RoutingService routingService) {
        this.tripService = tripService;
        this.routingService = routingService;
    }

    @GetMapping("/health")
    public String health() {
        return "ok";
    }

    @PostMapping("/trips")
    public ResponseEntity<TripDto> create(@Valid @RequestBody CreateTripRequest req) {
        TripDto trip = tripService.create(req);
        return ResponseEntity.status(201).body(trip);
    }

    @GetMapping("/trips")
    public List<TripDto> list() {
        return tripService.findAll();
    }

    @GetMapping("/trips/{id}")
    public ResponseEntity<TripDto> getOne(@PathVariable UUID id) {
        return tripService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Plans a multimodal route between two geographic points and returns the
     * resulting ordered list of segments. The routing logic lives in
     * {@link RoutingService}.
     */
    @PostMapping("/trips/plan")
    public List<SegmentDto> plan(@Valid @RequestBody PlanTripRequest req) {
        return routingService.planTrip(req);
    }
}
