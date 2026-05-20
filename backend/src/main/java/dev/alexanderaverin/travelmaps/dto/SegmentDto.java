package dev.alexanderaverin.travelmaps.dto;

import dev.alexanderaverin.travelmaps.model.Segment;
import dev.alexanderaverin.travelmaps.model.TransportMode;

import java.time.Instant;
import java.util.UUID;

/**
 * Immutable response payload representing a {@link Segment}. JPA entities
 * are never exposed directly through the API surface.
 */
public record SegmentDto(
        UUID id,
        Integer orderIndex,
        TransportMode mode,
        Double originLat,
        Double originLng,
        Double destLat,
        Double destLng,
        Instant departTime,
        Instant arriveTime,
        Integer costCents,
        String description,
        String externalUrl
) {
    public static SegmentDto from(Segment s) {
        return new SegmentDto(
                s.getId(),
                s.getOrderIndex(),
                s.getMode(),
                s.getOriginLat(),
                s.getOriginLng(),
                s.getDestLat(),
                s.getDestLng(),
                s.getDepartTime(),
                s.getArriveTime(),
                s.getCostCents(),
                s.getDescription(),
                s.getExternalUrl()
        );
    }
}
