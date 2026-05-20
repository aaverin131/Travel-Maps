package dev.alexanderaverin.travelmaps.model;

/**
 * Modes of transport (or non-travel states) a trip segment can represent.
 * STAY = hotel / accommodation. STOP = arbitrary user-added waypoint (e.g. coffee break).
 */
public enum TransportMode {
    FLIGHT,
    DRIVE,
    TRANSIT,
    WALK,
    STAY,
    STOP
}
