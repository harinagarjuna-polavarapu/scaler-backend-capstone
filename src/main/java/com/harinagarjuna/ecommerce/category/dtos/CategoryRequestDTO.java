package com.harinagarjuna.ecommerce.category.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CategoryRequestDTO {

    @NotBlank(message = "Category title cannot be blank")
    @Size(min = 2, max = 50, message = "Category title must be between 2 and 50 characters")
    private String title;

}
