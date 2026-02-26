package com.challenge.notisys.producto.application.command.delete;

import com.challenge.notisys.common.mediator.RequestHandler;
import com.challenge.notisys.producto.domain.port.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeleteProductHandler implements RequestHandler<DeleteProductRequest, Void> {

    private final ProductRepository productRepository;
    //reemplazado por anotacion de lombok @RequiredArgsConstructor
    //IDep
    //public ProductCreatedHandler(ProductRepository productRepository) {
    //    this.productRepository = productRepository;
    // }

    /***
     * 1️⃣ Recibe el comando
     * 2️⃣ Construye el dominio
     * 3️⃣ Persiste
     * 4️⃣ Termina
     * @param request
     * @return
     */
    @Override
    public Void handle(DeleteProductRequest request) {
        productRepository.deleteById(request.getId());
        return null;
    }

    @Override
    public Class<DeleteProductRequest> getRequestType() {
        return DeleteProductRequest.class;
    }
}
