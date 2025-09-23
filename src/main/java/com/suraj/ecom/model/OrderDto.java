package com.suraj.ecom.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;



@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OrderDto {
	private Long basketId;
    private Long deliveryFee;
    private ShippingAddress shippingAddress;
}
