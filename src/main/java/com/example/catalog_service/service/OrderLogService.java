package com.example.catalog_service.service;

import com.example.catalog_service.entity.OrdersLog;
import com.example.catalog_service.repository.OrderLogRepository;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class OrderLogService {

  private final   OrderLogRepository orderLogRepository;

    public OrderLogService(OrderLogRepository orderLogRepository) {
        this.orderLogRepository = orderLogRepository;
    }


    @PostAuthorize("returnObject.createdBy == authentication.name")
    public OrdersLog getOrdersLog(Long id) {
        return orderLogRepository.findById(id).get();
    }

    public OrdersLog postOrdersLog(OrdersLog log) {
       return orderLogRepository.save(log);
    }
}