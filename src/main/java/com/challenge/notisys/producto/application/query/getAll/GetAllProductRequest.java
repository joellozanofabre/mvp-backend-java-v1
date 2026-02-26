package com.challenge.notisys.producto.application.query.getAll;

import com.challenge.notisys.common.mediator.Request;
import lombok.AllArgsConstructor;
import lombok.Data;

//Es un Command. Caso de uso
//Aplicacion conoce a dominio
@AllArgsConstructor
@Data
public class GetAllProductRequest implements Request<GetAllProductResponse> {
   
}
