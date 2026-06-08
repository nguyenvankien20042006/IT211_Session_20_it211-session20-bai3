package com.example.bai3.model.dto.response;

import com.example.bai3.model.entity.PurchaseOrder;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class OrderSummaryDTO {
    private Double totalSpent;
    private List<String> purchasedItems;
}
