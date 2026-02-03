package com.eidiko.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@Getter @Setter
@ToString
public class ProductDTO {
    private Long productId;
    private String name;
    private String description;
    private String quantity;
    private BigDecimal price;
}
