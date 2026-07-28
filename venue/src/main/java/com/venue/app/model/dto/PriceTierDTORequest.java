package com.venue.app.model.dto;

import java.math.BigDecimal;
import java.util.List;

public class PriceTierDTORequest {

    private BigDecimal price;
    private List<LayoutRowDTORequest> rows;

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public List<LayoutRowDTORequest> getRows() {
        return rows;
    }

    public void setRows(List<LayoutRowDTORequest> rows) {
        this.rows = rows;
    }
}