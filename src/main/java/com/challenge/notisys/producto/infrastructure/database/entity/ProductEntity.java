package com.challenge.notisys.producto.infrastructure.database.entity;

import lombok.Data;

@Data
public class ProductEntity {
    private Long id;
    private String name;
    private String description;
    private Double price;
    private String category;
}
