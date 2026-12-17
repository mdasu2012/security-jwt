package com.example.catalog_service.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Data
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "orderslog")
public class OrdersLog {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    private String action;

    private String createdBy;
    private LocalDateTime createdTime;

    public OrdersLog( String action, String createdBy, LocalDateTime createdTime) {
        this.action = action;
        this.createdBy = createdBy;
        this.createdTime = createdTime;
    }
}

