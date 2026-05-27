package com.reptithcm.edu.assign02.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Getter
public class OrderRequest {
    private String customerName ;
    private String address;
    private String  productId;
    private int quantity;
}
