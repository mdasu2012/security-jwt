package com.example.catalog_service.controller;

import com.example.catalog_service.entity.Orders;
import com.example.catalog_service.entity.Permissions;
import com.example.catalog_service.repository.OrdeRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.springframework.security.authorization.AuthorityAuthorizationManager.hasAuthority;


@RestController
@RequestMapping(value = "/orders/")
public class CatalogController {

    @Autowired
    private OrdeRepository ordeRepository;

    @PostConstruct
    public void initOrders(){
        ordeRepository.saveAll(Stream.of(
                new Orders("mobile", "electronics", "white", 20000 ),
                new Orders("T-Shirt", "cloths", "black", 200 ),
                new Orders("Jeans", "cloths", "white", 999 ),
                new Orders("Laptop", "electronics", "white", 25000 ),
                new Orders("digital watch", "electronics", "black", 2500 ),
                new Orders("Fan", "electronics", "white", 5000 )

        ).collect(Collectors.toList()));
    }

    @GetMapping
    @PreAuthorize("hasAuthority('ORDER_READ')")
    public List<Orders> getOrders(){
       return  ordeRepository.findAll();
    }

    @GetMapping("{category}")
    @PreAuthorize("hasAuthority('ORDER_READ')")
    public List<Orders> getOrdersByCategory(@PathVariable String category){
        return  ordeRepository.findByCategory(category);
    }

    @PostMapping("/add")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public Orders postOrders(@RequestBody Orders orders){
        return  ordeRepository.save(orders);
    }

    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasAuthority('ORDER_DELETE')")
    public void deleteOrder(@PathVariable(value = "id") Integer orderId){
          ordeRepository.deleteById(orderId);
    }











}
