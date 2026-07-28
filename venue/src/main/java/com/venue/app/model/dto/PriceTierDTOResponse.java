package com.venue.app.model.dto;
import java.math.BigDecimal;
import java.util.List;
public class PriceTierDTOResponse {
    private Long id;
    private Integer tierIndex;
    private BigDecimal price;
    private List<LayoutRowDTOResponse> layoutRows;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public List<LayoutRowDTOResponse> getLayoutRows() {
        return layoutRows;
    }

    public void setLayoutRows(List<LayoutRowDTOResponse> layoutRows) {
        this.layoutRows = layoutRows;
    }
}