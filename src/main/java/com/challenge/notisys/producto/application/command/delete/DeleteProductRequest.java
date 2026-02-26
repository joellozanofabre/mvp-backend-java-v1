package com.challenge.notisys.producto.application.command.delete;

import com.challenge.notisys.common.mediator.Request;
import lombok.AllArgsConstructor;
import lombok.Data;

//Es un Command. Caso de uso
@Data
@AllArgsConstructor
public class DeleteProductRequest implements Request<Void> {
    private Long id;
}
