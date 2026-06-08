package com.example.bai3.service;

import com.example.bai3.model.dto.response.OrderSummaryDTO;
import com.example.bai3.model.entity.AppUser;
import com.example.bai3.model.entity.PurchaseOrder;
import com.example.bai3.repository.PurchaseOrderRepository;
import com.example.bai3.security.principal.AppUserPrincipal;
import lombok.AllArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class PurchaseOrderService {
    private final PurchaseOrderRepository purchaseOrderRepository;

    public OrderSummaryDTO orderSummary() {
        // Lấy người dùng đang đăng nhập
        AppUserPrincipal appUserPrincipal = (AppUserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        AppUser appUser = appUserPrincipal.getAppUser();
        // Lấy danh sách đơn hàng đã hoàn thành
        List<PurchaseOrder> purchaseOrders =
                purchaseOrderRepository.findByUserAndStatus(appUser, "COMPLETED");
        // Danh sách ghi tên các sản phẩm
        List<String> productNames = new ArrayList<>();
        // Lưu tổng tiền
        Double totalSpent = 0.0;
        for (PurchaseOrder purchaseOrder : purchaseOrders) {
            totalSpent += purchaseOrder.getItems()
                    .stream()
                    .mapToDouble(item -> item.getUnitPrice() * item.getQuantity())
                    .sum();

            List<String> names = purchaseOrder.getItems()
                    .stream()
                    .map(item -> item.getProduct().getName())
                    .toList();

            productNames.addAll(names);
        }
        return new OrderSummaryDTO(totalSpent, productNames);
    }
}
