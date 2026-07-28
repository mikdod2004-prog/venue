package com.venue.app.model.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "price_tiers")
public class PriceTier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "layout_id", nullable = false)
    private EventLayout eventLayout;

    @Column(name = "tier_index", nullable = false)
    private Integer tierIndex;

    @Column(precision = 10, scale = 2)
    private BigDecimal price;

    @OneToMany(mappedBy = "priceTier", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LayoutRow> layoutRows;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public EventLayout getEventLayout() {
        return eventLayout;
    }

    public void setEventLayout(EventLayout eventLayout) {
        this.eventLayout = eventLayout;
    }

    public Integer getTierIndex() {
        return tierIndex;
    }

    public void setTierIndex(Integer tierIndex) {
        this.tierIndex = tierIndex;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public List<LayoutRow> getLayoutRows() {
        return layoutRows;
    }

    public void setLayoutRows(List<LayoutRow> layoutRows) {
        this.layoutRows = layoutRows;
    }
}