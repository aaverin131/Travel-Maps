package dev.alexanderaverin.travelmaps.dto;

import jakarta.validation.constraints.NotNull;

/**
 * Request payload describing a trip-planning query: the geographic origin
 * and destination for which a multimodal route should be produced.
 */
public record PlanTripRequest(
        @NotNull Double originLat,
        @NotNull Double originLng,
        @NotNull Double destLat,
        @NotNull Double destLng
) {}
