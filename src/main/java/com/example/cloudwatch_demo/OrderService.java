package com.example.cloudwatch_demo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
public class OrderService {
    private static final Logger logger = LoggerFactory.getLogger(OrderService.class);
    
    private final InventoryService inventoryService;
    private final PaymentClient paymentClient;

    public OrderService(InventoryService inventoryService, PaymentClient paymentClient) {
        this.inventoryService = inventoryService;
        this.paymentClient = paymentClient;
    }

    public OrderResponse processOrder(OrderRequest request) {
        // Generate a unique business ID for this specific order
        String orderId = "ORD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        
        try {
            // --- MDC MAGIC HAPPENS HERE ---
            // By adding orderId to the Mapped Diagnostic Context (MDC), ALL subsequent
            // log statements in this thread (even in PaymentClient or InventoryService)
            // will automatically include this orderId!
            MDC.put("orderId", orderId);
            
            logger.info("Starting processing for new order from customerId: {}", request.getCustomerId());
            logger.debug("Full order payload: {}", request);
            
            // 1. Inventory Check
            inventoryService.checkAndReserveInventory(request.getItemId(), request.getQuantity());
            
            // 2. Payment Processing
            paymentClient.chargePayment(request.getCustomerId(), request.getPaymentToken());
            
            // 3. Complete
            logger.info("Order successfully processed and confirmed.");
            return new OrderResponse(orderId, "SUCCESS", "Order completed.");
            
        } catch (Exception e) {
            logger.error("Order processing failed: {}", e.getMessage(), e);
            return new OrderResponse(orderId, "FAILED", e.getMessage());
        } finally {
            // Always remove custom MDC keys when done so they don't leak into other requests
            // processed by the same thread from the thread pool pool.
            MDC.remove("orderId");
        }
    }
}
