package com.example.cloudwatch_demo;
import lombok.Data;
@Data
public class OrderRequest {
    private String customerId;
    private String itemId;
    private int quantity;
    private String paymentToken;
}
