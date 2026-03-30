package com.example.cloudwatch_demo;
import lombok.AllArgsConstructor;
import lombok.Data;
@Data
@AllArgsConstructor
public class OrderResponse {
    private String orderId;
    private String status;
    private String message;
}
