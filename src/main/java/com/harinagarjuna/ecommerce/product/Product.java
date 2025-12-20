package com.harinagarjuna.ecommerce.product;

import com.harinagarjuna.ecommerce.category.Category;
import com.harinagarjuna.ecommerce.common.model.BaseModel;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Getter
@Setter
@NoArgsConstructor
@Entity
@EntityListeners(AuditingEntityListener.class)
public class Product extends BaseModel {
    private String name;
    private String description;
    private Double price;
    private Integer stockQuantity;

    @ManyToOne
    private Category category;
}
