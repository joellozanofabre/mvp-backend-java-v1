package com.challenge.notisys.producto.infrastructure.api.mapper;

import com.challenge.notisys.producto.application.command.create.CreateProductRequest;
import com.challenge.notisys.producto.application.command.update.UpdateProductRequest;
import com.challenge.notisys.producto.domain.entity.Product;
import com.challenge.notisys.producto.infrastructure.api.dto.ProductDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

//“Genera automáticamente una implementación de esta interfaz en tiempo de compilación”.
@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,   //La implementación generada será un bean de Spring
        unmappedTargetPolicy = ReportingPolicy.ERROR)
//Si hay un campo en el objeto destino que no esté mapeado, el build debe fallar
public interface ProductMapper {

    //dato un productDto va a transformar osea va a hacer los mapeos en un producto Resquest
    CreateProductRequest mapToCreateProductRequest(ProductDto productDto);

    UpdateProductRequest mapToUpdateProductRequest(ProductDto productDto);


    ProductDto mapToProduct(Product product);
}
