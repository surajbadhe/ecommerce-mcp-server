package com.suraj.ecom.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AddItemRequest {
    private Long productId;
    private int quantity;
}
