package com.example.cloudwatch_demo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private static final Logger logger = LoggerFactory.getLogger(OrderController.class);
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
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
