package com.interview.practice.sorting;

import java.util.*;

/**
 * Comparable and Comparator Practice Problems
 * Implement proper sorting and comparison logic
 */
public class ComparatorProblems {

    /**
     * Problem 1: Create a Student class implementing Comparable
     * Sort by GPA (descending), then by name (ascending) for ties
     */
    public static class Student implements Comparable<Student> {
        private String name;
        private double gpa;
        private int age;
        
        public Student(String name, double gpa, int age) {
            this.name = name;
            this.gpa = gpa;
            this.age = age;
        }
        
        public String getName() { return name; }
        public double getGpa() { return gpa; }
        public int getAge() { return age; }
        
        @Override
        public int compareTo(Student other) {
            // TODO: Implement comparison logic
            throw new UnsupportedOperationException("Not implemented yet");
        }
        
        @Override
        public String toString() {
            return String.format("Student{name='%s', gpa=%.2f, age=%d}", name, gpa, age);
        }
    }

    /**
     * Problem 2: Create a custom comparator for Employee
     * Sort by department, then salary (descending), then name
     */
    public static class Employee {
        private String name;
        private String department;
        private double salary;
        
        public Employee(String name, String department, double salary) {
            this.name = name;
            this.department = department;
            this.salary = salary;
        }
        
        public String getName() { return name; }
        public String getDepartment() { return department; }
        public double getSalary() { return salary; }
        
        @Override
        public String toString() {
            return String.format("Employee{name='%s', dept='%s', salary=%.2f}", 
                    name, department, salary);
        }
    }
    
    /**
     * Create a Comparator for Employee sorting
     */
    public static Comparator<Employee> createEmployeeComparator() {
        // TODO: Implement multi-level comparator
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Problem 3: Create a Product class with multiple sorting strategies
     */
    public static class Product {
        private String name;
        private double price;
        private int rating; // 1-5
        private String category;
        
        public Product(String name, double price, int rating, String category) {
            this.name = name;
            this.price = price;
            this.rating = rating;
            this.category = category;
        }
        
        public String getName() { return name; }
        public double getPrice() { return price; }
        public int getRating() { return rating; }
        public String getCategory() { return category; }
        
        @Override
        public String toString() {
            return String.format("Product{name='%s', price=%.2f, rating=%d, category='%s'}", 
                    name, price, rating, category);
        }
    }
    
    /**
     * Sort by price ascending
     */
    public static Comparator<Product> byPrice() {
        // TODO: Implement
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Sort by rating descending, then price ascending for ties
     */
    public static Comparator<Product> byRatingThenPrice() {
        // TODO: Implement
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Sort by category, then by value (rating/price ratio) descending
     */
    public static Comparator<Product> byCategoryAndValue() {
        // TODO: Implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Problem 4: Sort a list of custom objects with null handling
     */
    public static class Transaction {
        private String id;
        private Double amount; // Can be null
        private String status;
        
        public Transaction(String id, Double amount, String status) {
            this.id = id;
            this.amount = amount;
            this.status = status;
        }
        
        public String getId() { return id; }
        public Double getAmount() { return amount; }
        public String getStatus() { return status; }
        
        @Override
        public String toString() {
            return String.format("Transaction{id='%s', amount=%s, status='%s'}", 
                    id, amount, status);
        }
    }
    
    /**
     * Create comparator that handles null amounts (nulls last)
     * Sort by amount descending, then by id ascending
     */
    public static Comparator<Transaction> createNullSafeComparator() {
        // TODO: Implement with null handling
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Problem 5: Implement TreeSet ordering for custom object
     */
    public static class Task implements Comparable<Task> {
        private String title;
        private int priority; // 1 (highest) to 5 (lowest)
        private long createdTime;
        
        public Task(String title, int priority, long createdTime) {
            this.title = title;
            this.priority = priority;
            this.createdTime = createdTime;
        }
        
        public String getTitle() { return title; }
        public int getPriority() { return priority; }
        public long getCreatedTime() { return createdTime; }
        
        @Override
        public int compareTo(Task other) {
            // TODO: Sort by priority (ascending), then by creation time (ascending)
            throw new UnsupportedOperationException("Not implemented yet");
        }
        
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Task task = (Task) o;
            return priority == task.priority && 
                   createdTime == task.createdTime && 
                   Objects.equals(title, task.title);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(title, priority, createdTime);
        }
        
        @Override
        public String toString() {
            return String.format("Task{title='%s', priority=%d, created=%d}", 
                    title, priority, createdTime);
        }
    }

    /**
     * Problem 6: Reverse order sorting
     */
    public static class Event {
        private String name;
        private Date eventDate;
        
        public Event(String name, Date eventDate) {
            this.name = name;
            this.eventDate = eventDate;
        }
        
        public String getName() { return name; }
        public Date getEventDate() { return eventDate; }
        
        @Override
        public String toString() {
            return String.format("Event{name='%s', date=%s}", name, eventDate);
        }
    }
    
    /**
     * Create comparator for sorting events by date in reverse chronological order
     */
    public static Comparator<Event> reverseChronological() {
        // TODO: Implement reverse date sorting
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Problem 7: Chain multiple comparators
     * Sort by multiple fields with different orders
     */
    public static class Book {
        private String title;
        private String author;
        private int year;
        private double rating;
        
        public Book(String title, String author, int year, double rating) {
            this.title = title;
            this.author = author;
            this.year = year;
            this.rating = rating;
        }
        
        public String getTitle() { return title; }
        public String getAuthor() { return author; }
        public int getYear() { return year; }
        public double getRating() { return rating; }
        
        @Override
        public String toString() {
            return String.format("Book{title='%s', author='%s', year=%d, rating=%.1f}", 
                    title, author, year, rating);
        }
    }
    
    /**
     * Create comparator: author (asc), year (desc), rating (desc)
     */
    public static Comparator<Book> createBookComparator() {
        // TODO: Chain comparators properly
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Problem 8: Custom sorting with business logic
     */
    public static class Order {
        private String orderId;
        private String customerTier; // GOLD, SILVER, BRONZE
        private double totalAmount;
        private boolean isPriority;
        
        public Order(String orderId, String customerTier, double totalAmount, boolean isPriority) {
            this.orderId = orderId;
            this.customerTier = customerTier;
            this.totalAmount = totalAmount;
            this.isPriority = isPriority;
        }
        
        public String getOrderId() { return orderId; }
        public String getCustomerTier() { return customerTier; }
        public double getTotalAmount() { return totalAmount; }
        public boolean isPriority() { return isPriority; }
        
        @Override
        public String toString() {
            return String.format("Order{id='%s', tier='%s', amount=%.2f, priority=%b}", 
                    orderId, customerTier, totalAmount, isPriority);
        }
    }
    
    /**
     * Create comparator for order processing priority:
     * 1. Priority orders first
     * 2. Then by tier (GOLD > SILVER > BRONZE)
     * 3. Then by amount descending
     */
    public static Comparator<Order> createOrderProcessingComparator() {
        // TODO: Implement complex business logic sorting
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
