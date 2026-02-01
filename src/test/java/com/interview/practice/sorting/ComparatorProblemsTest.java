package com.interview.practice.sorting;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("Comparator and Comparable Problems Test Suite")
class ComparatorProblemsTest {

    @Test
    @DisplayName("Test 1: Student comparable - GPA descending, name ascending")
    void testStudentComparable() {
        List<ComparatorProblems.Student> students = Arrays.asList(
                new ComparatorProblems.Student("Alice", 3.8, 20),
                new ComparatorProblems.Student("Bob", 3.9, 21),
                new ComparatorProblems.Student("Charlie", 3.8, 22),
                new ComparatorProblems.Student("David", 3.9, 19)
        );
        
        Collections.sort(students);
        
        assertThat(students)
                .extracting(ComparatorProblems.Student::getName)
                .containsExactly("Bob", "David", "Alice", "Charlie");
    }

    @Test
    @DisplayName("Test 2: Employee comparator - dept, salary desc, name")
    void testEmployeeComparator() {
        List<ComparatorProblems.Employee> employees = Arrays.asList(
                new ComparatorProblems.Employee("Alice", "Engineering", 95000),
                new ComparatorProblems.Employee("Bob", "Sales", 85000),
                new ComparatorProblems.Employee("Charlie", "Engineering", 100000),
                new ComparatorProblems.Employee("David", "Engineering", 95000),
                new ComparatorProblems.Employee("Eve", "Sales", 90000)
        );
        
        employees.sort(ComparatorProblems.createEmployeeComparator());
        
        assertThat(employees)
                .extracting(ComparatorProblems.Employee::getName)
                .containsExactly("Charlie", "Alice", "David", "Eve", "Bob");
    }

    @Test
    @DisplayName("Test 3a: Product by price")
    void testProductByPrice() {
        List<ComparatorProblems.Product> products = Arrays.asList(
                new ComparatorProblems.Product("Laptop", 1200, 4, "Electronics"),
                new ComparatorProblems.Product("Mouse", 25, 5, "Electronics"),
                new ComparatorProblems.Product("Desk", 300, 4, "Furniture")
        );
        
        products.sort(ComparatorProblems.byPrice());
        
        assertThat(products)
                .extracting(ComparatorProblems.Product::getName)
                .containsExactly("Mouse", "Desk", "Laptop");
    }

    @Test
    @DisplayName("Test 3b: Product by rating then price")
    void testProductByRatingThenPrice() {
        List<ComparatorProblems.Product> products = Arrays.asList(
                new ComparatorProblems.Product("Laptop", 1200, 4, "Electronics"),
                new ComparatorProblems.Product("Mouse", 25, 5, "Electronics"),
                new ComparatorProblems.Product("Keyboard", 75, 5, "Electronics"),
                new ComparatorProblems.Product("Desk", 300, 4, "Furniture")
        );
        
        products.sort(ComparatorProblems.byRatingThenPrice());
        
        assertThat(products)
                .extracting(ComparatorProblems.Product::getName)
                .containsExactly("Mouse", "Keyboard", "Desk", "Laptop");
    }

    @Test
    @DisplayName("Test 3c: Product by category and value")
    void testProductByCategoryAndValue() {
        List<ComparatorProblems.Product> products = Arrays.asList(
                new ComparatorProblems.Product("Laptop", 1200, 4, "Electronics"),  // value: 0.0033
                new ComparatorProblems.Product("Mouse", 25, 5, "Electronics"),     // value: 0.2
                new ComparatorProblems.Product("Desk", 300, 4, "Furniture"),       // value: 0.0133
                new ComparatorProblems.Product("Chair", 200, 5, "Furniture")       // value: 0.025
        );
        
        products.sort(ComparatorProblems.byCategoryAndValue());
        
        // Within Electronics: Mouse (0.2) > Laptop (0.0033)
        // Within Furniture: Chair (0.025) > Desk (0.0133)
        assertThat(products)
                .extracting(ComparatorProblems.Product::getName)
                .containsExactly("Mouse", "Laptop", "Chair", "Desk");
    }

    @Test
    @DisplayName("Test 4: Transaction with null-safe comparator")
    void testNullSafeComparator() {
        List<ComparatorProblems.Transaction> transactions = Arrays.asList(
                new ComparatorProblems.Transaction("T1", 100.0, "COMPLETED"),
                new ComparatorProblems.Transaction("T2", null, "PENDING"),
                new ComparatorProblems.Transaction("T3", 200.0, "COMPLETED"),
                new ComparatorProblems.Transaction("T4", null, "FAILED"),
                new ComparatorProblems.Transaction("T5", 150.0, "COMPLETED")
        );
        
        transactions.sort(ComparatorProblems.createNullSafeComparator());
        
        // Should be: T3 (200), T5 (150), T1 (100), then nulls sorted by id
        assertThat(transactions)
                .extracting(ComparatorProblems.Transaction::getId)
                .containsExactly("T3", "T5", "T1", "T2", "T4");
    }

    @Test
    @DisplayName("Test 5: Task TreeSet ordering")
    void testTaskComparable() {
        Set<ComparatorProblems.Task> tasks = new TreeSet<>();
        
        tasks.add(new ComparatorProblems.Task("Fix bug", 1, 1000));
        tasks.add(new ComparatorProblems.Task("Review PR", 2, 900));
        tasks.add(new ComparatorProblems.Task("Update docs", 1, 1100));
        tasks.add(new ComparatorProblems.Task("Deploy", 3, 800));
        
        List<ComparatorProblems.Task> taskList = new ArrayList<>(tasks);
        
        assertThat(taskList)
                .extracting(ComparatorProblems.Task::getTitle)
                .containsExactly("Fix bug", "Update docs", "Review PR", "Deploy");
    }

    @Test
    @DisplayName("Test 6: Event reverse chronological order")
    void testReverseChronological() {
        Calendar cal = Calendar.getInstance();
        
        List<ComparatorProblems.Event> events = Arrays.asList(
                new ComparatorProblems.Event("Conference", new Date(cal.getTimeInMillis() + 86400000)),
                new ComparatorProblems.Event("Meeting", new Date(cal.getTimeInMillis())),
                new ComparatorProblems.Event("Launch", new Date(cal.getTimeInMillis() + 172800000))
        );
        
        events.sort(ComparatorProblems.reverseChronological());
        
        assertThat(events)
                .extracting(ComparatorProblems.Event::getName)
                .containsExactly("Launch", "Conference", "Meeting");
    }

    @Test
    @DisplayName("Test 7: Book chained comparator")
    void testBookComparator() {
        List<ComparatorProblems.Book> books = Arrays.asList(
                new ComparatorProblems.Book("Book1", "Alice", 2020, 4.5),
                new ComparatorProblems.Book("Book2", "Bob", 2021, 4.0),
                new ComparatorProblems.Book("Book3", "Alice", 2021, 4.8),
                new ComparatorProblems.Book("Book4", "Alice", 2021, 4.2),
                new ComparatorProblems.Book("Book5", "Alice", 2019, 4.0)
        );
        
        books.sort(ComparatorProblems.createBookComparator());
        
        // Alice: 2021 (4.8), 2021 (4.2), 2020 (4.5), 2019 (4.0)
        // Then Bob: 2021 (4.0)
        assertThat(books)
                .extracting(ComparatorProblems.Book::getTitle)
                .containsExactly("Book3", "Book4", "Book1", "Book5", "Book2");
    }

    @Test
    @DisplayName("Test 8: Order processing priority comparator")
    void testOrderProcessingComparator() {
        List<ComparatorProblems.Order> orders = Arrays.asList(
                new ComparatorProblems.Order("O1", "SILVER", 100, false),
                new ComparatorProblems.Order("O2", "GOLD", 200, true),
                new ComparatorProblems.Order("O3", "BRONZE", 150, false),
                new ComparatorProblems.Order("O4", "GOLD", 300, false),
                new ComparatorProblems.Order("O5", "SILVER", 250, true),
                new ComparatorProblems.Order("O6", "GOLD", 100, true)
        );
        
        orders.sort(ComparatorProblems.createOrderProcessingComparator());
        
        // Priority first: O2 (GOLD, 200), O6 (GOLD, 100), O5 (SILVER, 250)
        // Then non-priority: O4 (GOLD, 300), O1 (SILVER, 100), O3 (BRONZE, 150)
        assertThat(orders)
                .extracting(ComparatorProblems.Order::getOrderId)
                .containsExactly("O2", "O6", "O5", "O4", "O1", "O3");
    }
}
