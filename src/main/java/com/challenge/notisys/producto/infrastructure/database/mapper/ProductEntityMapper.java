package com.challenge.notisys.producto.infrastructure.database.mapper;

import com.challenge.notisys.producto.domain.entity.Product;
import com.challenge.notisys.producto.infrastructure.database.entity.ProductEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

/*** El proyecto Gana
 * ✔ Evita código repetitivo
 * ✔ Centraliza transformaciones
 * ✔ Reduce errores
 * ✔ Mantiene separación de capas
 * ✔ Mejora mantenibilidad
 * El mapper es un Adapter interno entre API y Application Layer.
 *
 * “Uso MapStruct para generar mapeos en compile-time entre DTOs de infraestructura y modelos del application layer, evitando que el dominio dependa de transporte HTTP y garantizando consistencia con ReportingPolicy.ERROR.”
 */
//Mapper le dice a dice a MapStruct:“Genera automáticamente una implementación de esta interfaz en tiempo de compilación”.
@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,   //La implementación generada será un Componente , un bean de Spring
        unmappedTargetPolicy = ReportingPolicy.ERROR)
//Si hay un campo en el objeto destino que no esté mapeado, el build falla.
public interface ProductEntityMapper {
    ProductEntity mapToProductEntity(Product product);

    Product mapToProduct(ProductEntity productEntity);


}
