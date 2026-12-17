package com.example.catalog_service.repository;

import com.example.catalog_service.entity.OrdersLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderLogRepository  extends JpaRepository<OrdersLog, Long> {

}
