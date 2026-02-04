package com.eidiko.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@Getter @Setter
@ToString
public class OrderWrapper {
    private List<RequestNewOrderDTO> orders;
}
