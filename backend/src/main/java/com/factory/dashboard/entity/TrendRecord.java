package com.factory.dashboard.entity;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "trend_records")
public class TrendRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "lot_id", nullable = false)
    private String lotId;

    @Column(name = "time")
    private Instant time;

    @Column(name = "total_count")
    private Integer totalCount;

    @Column(name = "ng_count")
    private Integer ngCount;

    @Column(name = "ng_rate")
    private Double ngRate;

    public TrendRecord() {}

    public TrendRecord(String lotId, Instant time, Integer totalCount, Integer ngCount, Double ngRate) {
        this.lotId = lotId;
        this.time = time;
        this.totalCount = totalCount;
        this.ngCount = ngCount;
        this.ngRate = ngRate;
    }

    public Long getId() { return id; }
    public String getLotId() { return lotId; }
    public void setLotId(String lotId) { this.lotId = lotId; }
    public Instant getTime() { return time; }
    public void setTime(Instant time) { this.time = time; }
    public Integer getTotalCount() { return totalCount; }
    public void setTotalCount(Integer totalCount) { this.totalCount = totalCount; }
    public Integer getNgCount() { return ngCount; }
    public void setNgCount(Integer ngCount) { this.ngCount = ngCount; }
    public Double getNgRate() { return ngRate; }
    public void setNgRate(Double ngRate) { this.ngRate = ngRate; }
}
