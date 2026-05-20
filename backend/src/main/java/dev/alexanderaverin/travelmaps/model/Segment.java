package dev.alexanderaverin.travelmaps.model;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

/**
 * A single leg of a trip. Trips are composed of segments ordered by
 * {@code orderIndex}. Monetary amounts are stored in cents to avoid
 * floating-point drift when summing costs across many segments.
 */
@Entity
@Table(name = "segments")
public class Segment {

    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "trip_id", nullable = false)
    private Trip trip;

    @Column(name = "order_index", nullable = false)
    private Integer orderIndex;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 16)
    private TransportMode mode;

    @Column(name = "origin_lat", nullable = false)
    private Double originLat;

    @Column(name = "origin_lng", nullable = false)
    private Double originLng;

    @Column(name = "dest_lat", nullable = false)
    private Double destLat;

    @Column(name = "dest_lng", nullable = false)
    private Double destLng;

    @Column(name = "depart_time")
    private Instant departTime;

    @Column(name = "arrive_time")
    private Instant arriveTime;

    @Column(name = "cost_cents")
    private Integer costCents;

    /** Free-form description: airline name, hotel name, "Tim Hortons", etc. */
    @Column(length = 512)
    private String description;

    /** Optional booking / ticket URL. */
    @Column(name = "external_url", length = 1024)
    private String externalUrl;

    protected Segment() {}

    public Segment(Trip trip, Integer orderIndex, TransportMode mode,
                   Double originLat, Double originLng,
                   Double destLat, Double destLng) {
        this.trip = trip;
        this.orderIndex = orderIndex;
        this.mode = mode;
        this.originLat = originLat;
        this.originLng = originLng;
        this.destLat = destLat;
        this.destLng = destLng;
    }

    public UUID getId() { return id; }

    public Trip getTrip() { return trip; }
    public void setTrip(Trip trip) { this.trip = trip; }

    public Integer getOrderIndex() { return orderIndex; }
    public void setOrderIndex(Integer orderIndex) { this.orderIndex = orderIndex; }

    public TransportMode getMode() { return mode; }
    public void setMode(TransportMode mode) { this.mode = mode; }

    public Double getOriginLat() { return originLat; }
    public void setOriginLat(Double originLat) { this.originLat = originLat; }

    public Double getOriginLng() { return originLng; }
    public void setOriginLng(Double originLng) { this.originLng = originLng; }

    public Double getDestLat() { return destLat; }
    public void setDestLat(Double destLat) { this.destLat = destLat; }

    public Double getDestLng() { return destLng; }
    public void setDestLng(Double destLng) { this.destLng = destLng; }

    public Instant getDepartTime() { return departTime; }
    public void setDepartTime(Instant departTime) { this.departTime = departTime; }

    public Instant getArriveTime() { return arriveTime; }
    public void setArriveTime(Instant arriveTime) { this.arriveTime = arriveTime; }

    public Integer getCostCents() { return costCents; }
    public void setCostCents(Integer costCents) { this.costCents = costCents; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getExternalUrl() { return externalUrl; }
    public void setExternalUrl(String externalUrl) { this.externalUrl = externalUrl; }
}
