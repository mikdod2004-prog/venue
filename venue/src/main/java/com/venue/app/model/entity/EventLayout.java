package com.venue.app.model.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "event_layout")
public class EventLayout {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String conformation;

    @Column(name = "same_price", nullable = false)
    private Boolean samePrice = false;

    @Column(name = "global_price", precision = 10, scale = 2)
    private BigDecimal globalPrice;

    @OneToMany(mappedBy = "eventLayout", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PriceTier> priceTiers;

    @OneToMany(mappedBy = "eventLayout")
    private List<Ticket> tickets;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getConformation() {
        return conformation;
    }

    public void setConformation(String conformation) {
        this.conformation = conformation;
    }

    public Boolean getSamePrice() {
        return samePrice;
    }

    public void setSamePrice(Boolean samePrice) {
        this.samePrice = samePrice;
    }

    public BigDecimal getGlobalPrice() {
        return globalPrice;
    }

    public void setGlobalPrice(BigDecimal globalPrice) {
        this.globalPrice = globalPrice;
    }

    public List<PriceTier> getPriceTiers() {
        return priceTiers;
    }

    public void setPriceTiers(List<PriceTier> priceTiers) {
        this.priceTiers = priceTiers;
    }

    public List<Ticket> getTickets() {
        return tickets;
    }

    public void setTickets(List<Ticket> tickets) {
        this.tickets = tickets;
    }
}