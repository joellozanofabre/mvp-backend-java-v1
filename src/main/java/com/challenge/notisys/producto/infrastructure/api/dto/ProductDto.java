package com.challenge.notisys.producto.infrastructure.api.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.Length;

/***
 *  Una clase especial e inmutable diseñada para representar datos.
 *  campos son provate final, no hay setters
 *  Es ideal para:  DTOs, Requests, Responses, Value Objects
 */
public record ProductDto(Long id,
                         @NotBlank(message = "Name is required")
                         String name,
                         @Length(min = 5, max = 255, message = "Description must be between 5 and 255")
                         String description,
                         @DecimalMin(value = "0.01", inclusive = false)
                         @DecimalMax(value = "999.99", inclusive = false)
                         Double price,
                         String category) {

}
