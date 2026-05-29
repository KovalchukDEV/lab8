package com.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.Random;
import java.util.concurrent.TimeUnit;

public class LogDemoApp {

    private static final Logger logger = LoggerFactory.getLogger(LogDemoApp.class);

    private static final String[] USERS = { "alice", "bob", "charlie", "diana", "eve" };
    private static final String[] ACTIONS = { "LOGIN", "LOGOUT", "PURCHASE", "VIEW_PRODUCT", "ADD_TO_CART",
            "CHECKOUT" };
    private static final String[] PRODUCTS = { "Laptop", "Phone", "Tablet", "Headphones", "Monitor" };

    public static void main(String[] args) throws InterruptedException {
        logger.info("Application starting up...");
        logger.info("EFK Demo App v1.0 initialized");

        Random random = new Random();
        int iteration = 0;

        while (true) {
            iteration++;
            logger.debug("Heartbeat iteration={}", iteration);

            // Simulate user activity
            String user = USERS[random.nextInt(USERS.length)];
            String action = ACTIONS[random.nextInt(ACTIONS.length)];

            switch (action) {
                case "LOGIN":
                    logger.info("User logged in user={} ip=192.168.1.{}", user, random.nextInt(255));
                    break;

                case "LOGOUT":
                    logger.info("User logged out user={} session_duration_sec={}", user, random.nextInt(3600));
                    break;

                case "PURCHASE":
                    String product = PRODUCTS[random.nextInt(PRODUCTS.length)];
                    double price = 100 + random.nextDouble() * 900;
                    logger.info("Purchase completed user={} product={} price={:.2f} currency=USD",
                            user, product, price);
                    break;

                case "VIEW_PRODUCT":
                    String viewed = PRODUCTS[random.nextInt(PRODUCTS.length)];
                    logger.debug("Product viewed user={} product={}", user, viewed);
                    break;

                case "ADD_TO_CART":
                    String cartProduct = PRODUCTS[random.nextInt(PRODUCTS.length)];
                    logger.info("Added to cart user={} product={} quantity={}", user, cartProduct,
                            random.nextInt(5) + 1);
                    break;

                case "CHECKOUT":
                    logger.info("Checkout initiated user={} items_count={}", user, random.nextInt(10) + 1);
                    break;
            }

            // Randomly simulate warnings and errors
            int roll = random.nextInt(10);
            if (roll == 0) {
                logger.warn("Slow database query detected query_time_ms={} threshold_ms=500",
                        500 + random.nextInt(2000));
            } else if (roll == 1) {
                logger.error("Payment gateway timeout user={} attempt={}", user, random.nextInt(3) + 1);
            } else if (roll == 2) {
                logger.warn("High memory usage percent={}", 70 + random.nextInt(30));
            }

            // Simulate occasional critical errors
            if (random.nextInt(20) == 0) {
                try {
                    throw new RuntimeException("Simulated database connection error");
                } catch (RuntimeException e) {
                    logger.error("Critical error occurred module=database", e);
                }
            }

            TimeUnit.SECONDS.sleep(2);
        }
    }
}