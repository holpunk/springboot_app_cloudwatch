package com.example.cloudwatch_demo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;

@RestController
@RequestMapping("/api/orders")
@Tag(name = "Order Processing API", description = "Operations pertaining to placing and managing orders")
public class OrderController {
    private static final Logger logger = LoggerFactory.getLogger(OrderController.class);
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    @Operation(summary = "Place a new order", description = "Validates inventory, processes payment securely and logs the transaction context using MDC.")
    @ApiResponse(responseCode = "200", description = "Order successfully created", content = @Content(schema = @Schema(implementation = OrderResponse.class)))
    @ApiResponse(responseCode = "400", description = "Invalid payload provided", content = @Content)
    @ApiResponse(responseCode = "500", description = "Internal server error (e.g. payment failed)", content = @Content)
    public ResponseEntity<OrderResponse> placeOrder(@RequestBody OrderRequest request) {
        logger.info("REST /api/orders hit.");
        
        if (request.getItemId() == null || request.getQuantity() <= 0) {
            logger.error("Invalid order payload received.");
            return ResponseEntity.badRequest().body(new OrderResponse(null, "FAILED", "Invalid Payload"));
        }

        OrderResponse response = orderService.processOrder(request);
        
        if ("SUCCESS".equals(response.getStatus())) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.status(500).body(response);
        }
    }
}
