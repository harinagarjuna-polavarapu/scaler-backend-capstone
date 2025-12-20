package com.harinagarjuna.ecommerce.product.dtos;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductRequestDTO {

    @NotBlank
    private String name;

    private String description;

    @PositiveOrZero
    private Double price;

    @Min(0)
    private Integer stockQuantity;

    @NotNull
    private Long categoryId;
}