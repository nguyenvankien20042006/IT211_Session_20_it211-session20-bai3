package com.example.bai3.repository;

import com.example.bai3.model.entity.AppUser;
import com.example.bai3.model.entity.PurchaseOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PurchaseOrderRepository extends JpaRepository<PurchaseOrder, Long> {
    List<PurchaseOrder> findByUserAndStatus(AppUser user, String status);
}
