package com.challenge.notisys.producto.application.command.create;

import com.challenge.notisys.common.mediator.Request;
import lombok.Data;

//Es un Command. Caso de uso
@Data
public class CreateProductRequest implements Request<Void> {
    private Long id;
    private String name;
    private String description;
    private Double price;
    private String category;
}
