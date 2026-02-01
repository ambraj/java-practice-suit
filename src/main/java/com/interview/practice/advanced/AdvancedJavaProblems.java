package com.interview.practice.advanced;

import java.util.*;
import java.util.function.*;

/**
 * Exception Handling and Optional Practice Problems
 */
public class AdvancedJavaProblems {

    // ==================== EXCEPTION HANDLING ====================
    
    /**
     * Problem 1: Create custom exception hierarchy
     */
    public static class PaymentException extends Exception {
        // TODO: Implement custom exception with message and cause
        public PaymentException(String message) {
            super(message);
        }
        
        public PaymentException(String message, Throwable cause) {
            super(message, cause);
        }
    }
    
    public static class InsufficientFundsException extends PaymentException {
        private double availableBalance;
        private double requestedAmount;
        
        public InsufficientFundsException(double available, double requested) {
            super(String.format("Insufficient funds: available=%.2f, requested=%.2f", 
                    available, requested));
            this.availableBalance = available;
            this.requestedAmount = requested;
        }
        
        public double getAvailableBalance() { return availableBalance; }
        public double getRequestedAmount() { return requestedAmount; }
    }
    
    public static class InvalidAccountException extends PaymentException {
        public InvalidAccountException(String accountId) {
            super("Invalid account: " + accountId);
        }
    }

    /**
     * Problem 2: Implement proper exception handling with try-with-resources
     */
    public static class ResourceManager implements AutoCloseable {
        private String resourceName;
        private boolean isOpen;
        
        public ResourceManager(String resourceName) {
            this.resourceName = resourceName;
            this.isOpen = true;
        }
        
        public String read() throws Exception {
            if (!isOpen) {
                throw new IllegalStateException("Resource is closed");
            }
            // TODO: Simulate read operation
            return "Data from " + resourceName;
        }
        
        @Override
        public void close() throws Exception {
            isOpen = false;
        }
        
        public boolean isOpen() {
            return isOpen;
        }
    }
    
    /**
     * Use try-with-resources to safely read from multiple resources
     */
    public static String readFromMultipleResources(List<String> resourceNames) {
        // TODO: Implement try-with-resources for multiple resources
        // Should properly close all resources even if exception occurs
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Problem 3: Exception translation and wrapping
     */
    public static class DataAccessService {
        
        public String fetchData(String id) throws PaymentException {
            // TODO: Simulate fetching data that might throw various exceptions
            // Translate low-level exceptions to high-level PaymentException
            throw new UnsupportedOperationException("Not implemented yet");
        }
    }

    // ==================== OPTIONAL API ====================
    
    /**
     * Problem 4: Use Optional to handle nullable values
     */
    public static class UserService {
        private Map<String, User> users = new HashMap<>();
        
        public UserService() {
            users.put("user1", new User("user1", "Alice", "alice@example.com"));
            users.put("user2", new User("user2", "Bob", null)); // No email
        }
        
        /**
         * Find user by ID, return Optional
         */
        public Optional<User> findById(String id) {
            // TODO: Implement using Optional
            throw new UnsupportedOperationException("Not implemented yet");
        }
        
        /**
         * Get user email or default value
         */
        public String getUserEmail(String userId, String defaultEmail) {
            // TODO: Use Optional to get email or return default
            throw new UnsupportedOperationException("Not implemented yet");
        }
        
        /**
         * Get uppercase email if user and email exist
         */
        public Optional<String> getUppercaseEmail(String userId) {
            // TODO: Chain Optional operations
            throw new UnsupportedOperationException("Not implemented yet");
        }
    }
    
    public static class User {
        private String id;
        private String name;
        private String email;
        
        public User(String id, String name, String email) {
            this.id = id;
            this.name = name;
            this.email = email;
        }
        
        public String getId() { return id; }
        public String getName() { return name; }
        public Optional<String> getEmail() { return Optional.ofNullable(email); }
    }

    /**
     * Problem 5: Optional in stream processing
     */
    public static class OrderService {
        
        /**
         * Find first order above threshold
         */
        public Optional<Order> findFirstHighValueOrder(List<Order> orders, double threshold) {
            // TODO: Use streams with Optional
            throw new UnsupportedOperationException("Not implemented yet");
        }
        
        /**
         * Get total of all orders, or zero if no orders
         */
        public double getTotalOrZero(List<Order> orders) {
            // TODO: Use Optional with reduce
            throw new UnsupportedOperationException("Not implemented yet");
        }
        
        /**
         * Find order by ID and apply discount if found
         */
        public Optional<Order> findAndApplyDiscount(List<Order> orders, String orderId, double discount) {
            // TODO: Use Optional.map to transform
            throw new UnsupportedOperationException("Not implemented yet");
        }
    }
    
    public static class Order {
        private String id;
        private double amount;
        
        public Order(String id, double amount) {
            this.id = id;
            this.amount = amount;
        }
        
        public String getId() { return id; }
        public double getAmount() { return amount; }
        
        public Order withDiscount(double discountPercent) {
            return new Order(this.id, this.amount * (1 - discountPercent / 100));
        }
        
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Order order = (Order) o;
            return Double.compare(order.amount, amount) == 0 && Objects.equals(id, order.id);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(id, amount);
        }
    }

    /**
     * Problem 6: OrElse vs OrElseGet
     */
    public static class ConfigService {
        private Map<String, String> config = new HashMap<>();
        
        /**
         * Get config value or compute expensive default
         * Should use orElseGet to avoid unnecessary computation
         */
        public String getConfigOrDefault(String key) {
            // TODO: Use Optional.ofNullable with orElseGet
            throw new UnsupportedOperationException("Not implemented yet");
        }
        
        private String computeExpensiveDefault() {
            // Simulate expensive operation
            return "DEFAULT_VALUE";
        }
    }

    /**
     * Problem 7: Optional.filter and ifPresent
     */
    public static class ValidationService {
        
        /**
         * Validate and process user if valid
         */
        public Optional<User> validateAndProcess(String userId, UserService userService) {
            // TODO: Use filter to validate, map to process
            // Only return user if name is not null and not empty
            throw new UnsupportedOperationException("Not implemented yet");
        }
        
        /**
         * Execute action only if user exists and has email
         */
        public void executeIfUserHasEmail(String userId, UserService userService, Consumer<String> action) {
            // TODO: Use flatMap and ifPresent
            throw new UnsupportedOperationException("Not implemented yet");
        }
    }

    /**
     * Problem 8: Exception handling in functional style
     */
    @FunctionalInterface
    public interface CheckedFunction<T, R> {
        R apply(T t) throws Exception;
    }
    
    /**
     * Wrap checked exception in unchecked
     */
    public static <T, R> Function<T, R> unchecked(CheckedFunction<T, R> function) {
        // TODO: Implement wrapper that converts checked to unchecked exception
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Use the unchecked wrapper in stream
     */
    public static List<String> processWithExceptions(List<String> inputs) {
        // TODO: Use unchecked wrapper to handle checked exceptions in stream
        // Simulate operation that throws checked exception
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Problem 9: Multiple Optional handling
     */
    public static class CompositeService {
        
        /**
         * Combine two optionals - return value only if both present
         */
        public <T, U, R> Optional<R> combineOptionals(
                Optional<T> opt1, 
                Optional<U> opt2, 
                BiFunction<T, U, R> combiner) {
            // TODO: Implement combining two optionals
            throw new UnsupportedOperationException("Not implemented yet");
        }
        
        /**
         * Find first non-empty optional from list
         */
        public <T> Optional<T> findFirstPresent(List<Optional<T>> optionals) {
            // TODO: Return first non-empty optional
            throw new UnsupportedOperationException("Not implemented yet");
        }
    }

    /**
     * Problem 10: Optional with custom objects and null safety
     */
    public static class AddressService {
        
        public Optional<String> getCity(Person person) {
            // TODO: Safely navigate person -> address -> city using Optional
            // Handle null at any level
            throw new UnsupportedOperationException("Not implemented yet");
        }
        
        public String getCityOrDefault(Person person, String defaultCity) {
            // TODO: Get city or return default, handling all nulls
            throw new UnsupportedOperationException("Not implemented yet");
        }
    }
    
    public static class Person {
        private String name;
        private Address address;
        
        public Person(String name, Address address) {
            this.name = name;
            this.address = address;
        }
        
        public String getName() { return name; }
        public Optional<Address> getAddress() { return Optional.ofNullable(address); }
    }
    
    public static class Address {
        private String street;
        private String city;
        private String zipCode;
        
        public Address(String street, String city, String zipCode) {
            this.street = street;
            this.city = city;
            this.zipCode = zipCode;
        }
        
        public Optional<String> getStreet() { return Optional.ofNullable(street); }
        public Optional<String> getCity() { return Optional.ofNullable(city); }
        public Optional<String> getZipCode() { return Optional.ofNullable(zipCode); }
    }
}
