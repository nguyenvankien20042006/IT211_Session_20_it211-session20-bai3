package com.example.bai3.controller;

import com.example.bai3.model.dto.response.OrderSummaryDTO;
import com.example.bai3.service.PurchaseOrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/inventory/orders")
public class PurchaseOrderController {
    private final PurchaseOrderService purchaseOrderService;

    public PurchaseOrderController(PurchaseOrderService purchaseOrderService) {
        this.purchaseOrderService = purchaseOrderService;
    }

    @GetMapping("/my-summary")
    public ResponseEntity<OrderSummaryDTO> orderSummary() {
        return new ResponseEntity<>(purchaseOrderService.orderSummary(), HttpStatus.OK);
    }
}
