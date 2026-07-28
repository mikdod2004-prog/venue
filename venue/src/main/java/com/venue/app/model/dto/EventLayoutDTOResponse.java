package com.venue.app.model.dto;

import java.math.BigDecimal;
import java.util.List;

public class EventLayoutDTOResponse {
    private Long id;
    private String conformation;
    private Boolean samePrice;
    private BigDecimal globalPrice;
    private List<PriceTierDTOResponse> priceTiers;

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

    public List<PriceTierDTOResponse> getPriceTiers() {
        return priceTiers;
    }

    public void setPriceTiers(List<PriceTierDTOResponse> priceTiers) {
        this.priceTiers = priceTiers;
    }
}