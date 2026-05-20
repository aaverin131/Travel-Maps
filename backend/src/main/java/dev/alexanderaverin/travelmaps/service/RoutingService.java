package dev.alexanderaverin.travelmaps.service;

import dev.alexanderaverin.travelmaps.dto.PlanTripRequest;
import dev.alexanderaverin.travelmaps.dto.SegmentDto;
import dev.alexanderaverin.travelmaps.model.TransportMode;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

/**
 * Plans multimodal routes between two geographic points. A route is returned
 * as an ordered list of segments — typically a surface leg from the origin
 * to a departure airport, a flight, and a surface leg from the arrival
 * airport to the destination.
 *
 * The intended routing pipeline:
 * <ol>
 *   <li>Identify the nearest airport to each endpoint via PostGIS
 *       {@code ST_Distance} queries against a seeded airport table.</li>
 *   <li>Query the Amadeus Self-Service API for direct flight offers between
 *       those airports.</li>
 *   <li>Synthesise surface legs from each endpoint to its nearest airport.</li>
 *   <li>Compose the legs into an ordered, time-weighted list of segments.</li>
 * </ol>
 *
 * The current implementation returns a deterministic three-segment route
 * suitable for development and demonstration of the end-to-end request flow.
 */
@Service
public class RoutingService {

    public List<SegmentDto> planTrip(PlanTripRequest req) {
        return List.of(
                segment(0, TransportMode.DRIVE,
                        req.originLat(), req.originLng(),
                        req.originLat() + 0.1, req.originLng() + 0.1,
                        2500, "Surface transit to departure airport"),
                segment(1, TransportMode.FLIGHT,
                        req.originLat() + 0.1, req.originLng() + 0.1,
                        req.destLat() - 0.1, req.destLng() - 0.1,
                        45000, "Direct flight"),
                segment(2, TransportMode.DRIVE,
                        req.destLat() - 0.1, req.destLng() - 0.1,
                        req.destLat(), req.destLng(),
                        2800, "Surface transit from arrival airport")
        );
    }

    private SegmentDto segment(int order, TransportMode mode,
                               double oLat, double oLng,
                               double dLat, double dLng,
                               int costCents, String description) {
        return new SegmentDto(
                UUID.randomUUID(),
                order,
                mode,
                oLat, oLng, dLat, dLng,
                null, null,
                costCents,
                description,
                null
        );
    }
}
