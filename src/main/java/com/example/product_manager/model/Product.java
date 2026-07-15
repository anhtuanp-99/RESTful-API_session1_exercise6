package com.example.product_manager.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data    // Gộp getter, setter, toString, equals, hashCode
@NoArgsConstructor  // Constructor rỗng
@AllArgsConstructor     // Constructor đầy đủ
public class Product {
    private Long id;
    private String name;
    private double price;

}
