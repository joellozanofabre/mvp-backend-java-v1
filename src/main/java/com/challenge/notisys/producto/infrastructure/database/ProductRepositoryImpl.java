package com.challenge.notisys.producto.infrastructure.database;

import com.challenge.notisys.producto.domain.entity.Product;
import com.challenge.notisys.producto.domain.port.ProductRepository;
import com.challenge.notisys.producto.infrastructure.database.entity.ProductEntity;
import com.challenge.notisys.producto.infrastructure.database.mapper.ProductEntityMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ProductRepositoryImpl implements ProductRepository {

    private List<ProductEntity> products = new ArrayList<>();
    private final ProductEntityMapper productEntityMapper;

/*
    public ProductRepositoryImpl() {
        this.products = new ArrayList<>();
        //products.add(Product.builder().price(22.34).name("Chris").description("Chris").name("Tacos").id(1L).build());
        //products.add(Product.builder().price(12.34).name("Joel Lozano  ").description("developer").name("Tacos").id(2L).build());

    }
*/

    @Override
    public void save(Product product) {
        ProductEntity productEntity = productEntityMapper.mapToProductEntity(product);
        products.removeIf(p -> p.getId().equals(productEntity.getId()));
        products.add(productEntity);
    }

    //stream() Es una API introducida en Java 8 que permite procesar colecciones de manera funcional y declarativa.
    @Override
    public Optional<Product> findById(Long id) {
        return products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .map(productEntityMapper::mapToProduct);
    }

    @Override
    public List<Product> findAll() {
        return products.stream()
                .map(productEntityMapper::mapToProduct)
                .toList();
    }

    @Override
    public void deleteById(Long id) {
        products.removeIf(p -> p.getId().equals(id));
    }
}
