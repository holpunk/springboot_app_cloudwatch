package com.example.cloudwatch_demo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.Random;

@Service
public class InventoryService {
    private static final Logger logger = LoggerFactory.getLogger(InventoryService.class);
    private final Random random = new Random();

    public void checkAndReserveInventory(String itemId, int quantity) {
        logger.info("Reserving quantity {} for itemId '{}'.", quantity, itemId);
        
        // Simulating low stock warning condition (30% chance)
        if (random.nextInt(100) < 30) {
            logger.warn("Inventory for itemId '{}' is running critically low after this reservation.", itemId);
        }
    }
}
