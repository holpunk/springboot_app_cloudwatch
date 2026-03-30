package com.example.cloudwatch_demo;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

@Data
@Schema(description = "Object containing data required to place an e-commerce order")
public class OrderRequest {
    @Schema(description = "Unique identifier of the customer", example = "cust-123", requiredMode = Schema.RequiredMode.REQUIRED)
    private String customerId;
    
    @Schema(description = "The catalog item ID to purchase", example = "item-99", requiredMode = Schema.RequiredMode.REQUIRED)
    private String itemId;
    
    @Schema(description = "How many items to purchase", example = "2", requiredMode = Schema.RequiredMode.REQUIRED)
    private int quantity;
    
    @Schema(description = "Token representing a valid payment method", example = "valid", requiredMode = Schema.RequiredMode.REQUIRED)
    private String paymentToken;
}
