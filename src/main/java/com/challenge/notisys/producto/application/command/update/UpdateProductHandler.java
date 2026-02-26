package com.challenge.notisys.producto.application.command.update;

import com.challenge.notisys.common.mediator.RequestHandler;
import com.challenge.notisys.producto.domain.entity.Product;
import com.challenge.notisys.producto.domain.port.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UpdateProductHandler implements RequestHandler<UpdateProductRequest, Void> {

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
    public Void handle(UpdateProductRequest request) {
        Product product = Product.builder()
                .id(request.getId())
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .build();
        productRepository.save(product);
        return null;
    }

    @Override
    public Class<UpdateProductRequest> getRequestType() {
        return UpdateProductRequest.class;
    }
}
