package com.suraj.ecom.model;

import lombok.Data;
@Data
public class ShippingAddress {
    private String name;
    private String address1;
    private String city;
    private String state;
    private String zipcode;
}
