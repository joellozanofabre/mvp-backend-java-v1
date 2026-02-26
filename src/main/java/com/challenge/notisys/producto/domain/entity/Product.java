package com.challenge.notisys.producto.domain.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class Product {

    private Long id;
    private String name;
    private String description;
    private Double price;
    private String category;
}
