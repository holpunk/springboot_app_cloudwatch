package com.example.cloudwatch_demo;
import lombok.AllArgsConstructor;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

@Data
@AllArgsConstructor
@Schema(description = "Response returned after attempting to place an order")
public class OrderResponse {
    @Schema(description = "The generated business ID tracking this order in logs (MDC)", example = "ORD-4D9EFF06")
    private String orderId;
    
    @Schema(description = "The status of the transaction", example = "SUCCESS")
    private String status;
    
    @Schema(description = "Human readable detail about the transaction outcome", example = "Order completed.")
    private String message;
}
