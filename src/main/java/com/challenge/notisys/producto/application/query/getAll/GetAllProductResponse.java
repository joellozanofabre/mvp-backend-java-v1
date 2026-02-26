package com.challenge.notisys.producto.application.query.getAll;

import com.challenge.notisys.producto.domain.entity.Product;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

//Es un Command. Caso de uso
@AllArgsConstructor
@Data
public class GetAllProductResponse {
    private List<Product> products;
}
