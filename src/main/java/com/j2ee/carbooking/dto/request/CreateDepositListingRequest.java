package com.j2ee.carbooking.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateDepositListingRequest {
    @NotBlank
    private String orderId; // User chọn đơn nào muốn bán suất cọc

    @NotNull
    private Double sellingPrice; // Giá muốn bán (do user nhập, tối đa 60% tiền cọc)

    // Explicit getters/setters
    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }

    public Double getSellingPrice() { return sellingPrice; }
    public void setSellingPrice(Double sellingPrice) { this.sellingPrice = sellingPrice; }
}

