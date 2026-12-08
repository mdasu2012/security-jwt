package com.example.catalog_service.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "orders")
public class Orders {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    private String name;

    private String category;
    private String color;
    private Integer price;

    public Orders(String name, String category, String color, Integer price) {
        this.name = name;
        this.category = category;
        this.color = color;
        this.price = price;
    }
}
