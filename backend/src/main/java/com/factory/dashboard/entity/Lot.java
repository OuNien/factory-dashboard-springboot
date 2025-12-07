package com.factory.dashboard.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "lots")
public class Lot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "lot_id", nullable = false)
    private String lotId;

    private String product;

    public Lot() {}

    public Lot(String lotId, String product) {
        this.lotId = lotId;
        this.product = product;
    }

    public Long getId() { return id; }
    public String getLotId() { return lotId; }
    public void setLotId(String lotId) { this.lotId = lotId; }
    public String getProduct() { return product; }
    public void setProduct(String product) { this.product = product; }
}
