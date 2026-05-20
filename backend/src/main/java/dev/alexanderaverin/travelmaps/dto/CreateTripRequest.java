package dev.alexanderaverin.travelmaps.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateTripRequest(
        @NotBlank String name,
        @NotNull Double originLat,
        @NotNull Double originLng,
        @NotNull Double destLat,
        @NotNull Double destLng
) {}
