package com.example.cloudwatch_demo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import java.util.Random;

@Component
public class PaymentClient {
    private static final Logger logger = LoggerFactory.getLogger(PaymentClient.class);
    private final Random random = new Random();

    public void chargePayment(String customerId, String paymentToken) {
        logger.debug("Initiating external call to Payment Gateway for customerId: {}", customerId);
        
        try {
            // Simulate network latency (between 100ms and 500ms)
            long latency = 100 + random.nextInt(400);
            Thread.sleep(latency);
            logger.debug("Payment Gateway responded successfully in {} ms.", latency);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Simulating a failed payment token (e.g. invalid or expired)
        if ("invalid-token".equals(paymentToken)) {
            logger.error("Payment Gateway rejected the transaction. Invalid token provided.");
            throw new RuntimeException("Payment processing failed due to invalid token.");
        }
        
        // Simulate a random timeout / failure from the gateway (10% chance)
        if (random.nextInt(100) < 10) {
            logger.error("Payment Gateway timed out after waiting for response.");
            throw new RuntimeException("Payment Gateway Timeout.");
        }
    }
}
