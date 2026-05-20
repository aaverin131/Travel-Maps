package dev.alexanderaverin.travelmaps.dto;

import dev.alexanderaverin.travelmaps.model.Trip;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record TripDto(
        UUID id,
        String name,
        Double originLat,
        Double originLng,
        Double destLat,
        Double destLng,
        Instant createdAt,
        Instant updatedAt,
        List<SegmentDto> segments,
        Integer totalCostCents
) {
    public static TripDto from(Trip t) {
        List<SegmentDto> segmentDtos = t.getSegments().stream()
                .map(SegmentDto::from)
                .toList();

        Integer total = segmentDtos.stream()
                .map(SegmentDto::costCents)
                .filter(c -> c != null)
                .reduce(0, Integer::sum);

        return new TripDto(
                t.getId(),
                t.getName(),
                t.getOriginLat(),
                t.getOriginLng(),
                t.getDestLat(),
                t.getDestLng(),
                t.getCreatedAt(),
                t.getUpdatedAt(),
                segmentDtos,
                total
        );
    }
}
