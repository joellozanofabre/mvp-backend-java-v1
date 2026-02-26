package com.challenge.notisys.producto.application.query.getById;

import com.challenge.notisys.producto.domain.entity.Product;
import lombok.AllArgsConstructor;
import lombok.Data;

//Es un Command. Caso de uso
@AllArgsConstructor
@Data
public class GetProductByIdResponse {
    private Product product;
}
