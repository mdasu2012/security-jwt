package com.example.catalog_service.controller;

import com.example.catalog_service.entity.Orders;
import com.example.catalog_service.entity.OrdersLog;
import com.example.catalog_service.repository.OrdeRepository;
import com.example.catalog_service.service.OrderLogService;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;


@RestController
@RequestMapping(value = "/orderslogs")
public class OrderLogController {

    @Autowired
    private OrderLogService orderLogService;


    @GetMapping("/{id}")
    public OrdersLog getOrdersLog(@PathVariable(value = "id") Long id){
        return  orderLogService.getOrdersLog(id);
    }

    @PostMapping("/add")
    public OrdersLog postOrdersLog(@RequestBody OrdersLog log, Principal principal){
        log.setCreatedBy(principal.getName());
        log.setCreatedTime(LocalDateTime.now());
        return  orderLogService.postOrdersLog(log);
    }











}
