package com.challenge.notisys.producto.infrastructure.api;

import com.challenge.notisys.producto.infrastructure.api.dto.ProductDto;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Service
public interface ProductApi {
    public ResponseEntity<List<ProductDto>> getAllProducts(@RequestParam(required = false) String pageSize);

    public ResponseEntity<ProductDto> getProductById(@PathVariable Long id);

    public ResponseEntity<Void> saveProduct(@RequestBody ProductDto productDto);

    public ResponseEntity<Void> deleteProduct(@PathVariable Long id);

    public ResponseEntity<Void> updateProduct(@RequestBody ProductDto productDto);
}

