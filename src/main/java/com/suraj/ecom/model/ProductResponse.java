package com.suraj.ecom.model;

import lombok.Data;

// A simple DTO to match the JSON from your e-commerce API's product response
@Data
public class ProductResponse {
    private Long id;
    private String name;
    private String description;
    private Long price;
    private String productBrand;
    private String productType;
}
