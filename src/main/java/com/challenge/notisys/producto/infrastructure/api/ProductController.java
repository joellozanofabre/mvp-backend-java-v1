package com.challenge.notisys.producto.infrastructure.api;

import com.challenge.notisys.common.mediator.Mediator;
import com.challenge.notisys.producto.application.command.create.CreateProductRequest;
import com.challenge.notisys.producto.application.command.delete.DeleteProductRequest;
import com.challenge.notisys.producto.application.command.update.UpdateProductRequest;
import com.challenge.notisys.producto.application.query.getAll.GetAllProductRequest;
import com.challenge.notisys.producto.application.query.getAll.GetAllProductResponse;
import com.challenge.notisys.producto.application.query.getById.GetProductByIdRequest;
import com.challenge.notisys.producto.application.query.getById.GetProductByIdResponse;
import com.challenge.notisys.producto.infrastructure.api.dto.ProductDto;
import com.challenge.notisys.producto.infrastructure.api.mapper.ProductMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController implements ProductApi {

    private final Mediator mediator;
    private final ProductMapper productMapper;

    @GetMapping("")
    public ResponseEntity<List<ProductDto>> getAllProducts(@RequestParam(required = false) String pageSize) {
        GetAllProductResponse response = mediator.dispatch(new GetAllProductRequest());
        List<ProductDto> productDtos = response.getProducts().stream().map(productMapper::mapToProduct).toList();

        return ResponseEntity.ok(productDtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> getProductById(@PathVariable Long id) {
/*
        Product product = products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        String.format("Producto con ID %d no encontrado", id)
                ));

 */
        GetProductByIdResponse response = mediator.dispatch(new GetProductByIdRequest(id));
        ProductDto productDto = productMapper.mapToProduct(response.getProduct());
        return ResponseEntity.ok(productDto);
    }


    /**
     * Crea un nuevo producto en el catálogo.
     *
     * @param productDto Datos del producto a crear (sin ID o ID único)
     * @return ResponseEntity con HTTP 201 CREATED y location del nuevo recurso
     * @throws ResponseStatusException HTTP 400 BAD REQUEST si el producto es inválido
     */
    @PostMapping("")
    public ResponseEntity<Void> saveProduct(@RequestBody @Valid ProductDto productDto) {

        //Mapea a caso de uso
        CreateProductRequest request = productMapper.mapToCreateProductRequest(productDto);
        //El controller NO conoce: El handler ,El repository,El dominio
        //Solo conoce el Mediator.  Eso es desacoplamiento fuerte.
        mediator.dispatch(request);

        // return ResponseEntity.created(URI.create("/api/v1/products/".concat(product.getId().toString()))).build();
        URI location = URI.create("/api/v1/products/".concat(productDto.id().toString()));
        return ResponseEntity.created(location).build();
    }

    @PutMapping("")
    public ResponseEntity<Void> updateProduct(@RequestBody @Valid ProductDto productDto) {
/*
        Product updateProduct = products.stream()
                .filter(p -> p.getId().equals(product.getId()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Product not found"));

        updateProduct.setName(product.getName());
        updateProduct.setDescription(product.getDescription());
        updateProduct.setPrice(product.getPrice());
        updateProduct.setCategory(product.getCategory());

 */
        UpdateProductRequest request = productMapper.mapToUpdateProductRequest(productDto);
        mediator.dispatch(request);
        return ResponseEntity.noContent().build();
    }

    /**
     * Elimina un producto del catálogo por su ID.
     * <p>
     * Endpoint: DELETE /api/productos/{id}
     *
     * @param id Identificador único del producto a eliminar
     * @return ResponseEntity sin contenido:
     * - 204 No Content: Producto eliminado exitosamente
     * - 404 Not Found: No existe producto con el ID proporcionado
     * @apiNote Este método modifica la colección en memoria.
     * En una implementación real, debería persistir en base de datos.
     * @example DELETE /api/productos/123
     * Response:
     * - Si existe: 204 No Content
     * - Si no existe: 404 Not Found
     */


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        // Intenta eliminar el producto y verifica si se eliminó alguno
     /*
        boolean removed = products.removeIf(product -> product.getId().equals(id));
        // Retorna la respuesta apropiada según si se eliminó o no
        if (removed) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }

      */

        mediator.dispatch(new DeleteProductRequest(id));

        return ResponseEntity.notFound().build();
    }

}

