package com.eidiko.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter @Setter
@ToString
public class RequestNewOrderDTO {
    private Long productId;
    private Integer quantity;
}
