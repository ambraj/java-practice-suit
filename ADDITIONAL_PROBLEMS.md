# Additional Practice Problem Ideas

Problems you can add to extend this practice suite beyond what's available on LeetCode:

## 1. Collections Framework Deep Dive

### Custom HashMap Implementation
```java
/**
 * Implement a simplified HashMap from scratch
 * - Handle collisions using chaining
 * - Implement put, get, remove
 * - Handle resize when load factor exceeded
 */
public class CustomHashMap<K, V> {
    private static final int INITIAL_CAPACITY = 16;
    private static final float LOAD_FACTOR = 0.75f;
    // TODO: Implement
}
```

### LinkedHashMap LRU Cache
```java
/**
 * Use LinkedHashMap's access-order to implement LRU cache
 * Override removeEldestEntry
 */
public class LRUCacheWithLinkedHashMap<K, V> extends LinkedHashMap<K, V> {
    private final int capacity;
    // TODO: Implement
}
```

### TreeMap Range Operations
```java
/**
 * Practice TreeMap's range view operations
 * - subMap, headMap, tailMap
 * - ceilingEntry, floorEntry
 * - navigableKeySet
 */
public class TreeMapProblems {
    public Map<Integer, String> getRange(TreeMap<Integer, String> map, 
                                          int from, int to) {
        // TODO: Return submap from 'from' (inclusive) to 'to' (exclusive)
    }
}
```

## 2. Generics and Type Safety

### Generic Pair Class
```java
/**
 * Implement a type-safe Pair class
 * Support different types for first and second
 */
public class Pair<F, S> {
    private final F first;
    private final S second;
    
    // Add methods: getFirst, getSecond, swap, map, etc.
}
```

### Bounded Type Parameters
```java
/**
 * Implement a generic method that works only with Number types
 */
public class NumberOperations {
    public static <T extends Number> double sum(List<T> numbers) {
        // TODO: Sum all numbers
    }
    
    public static <T extends Comparable<T>> T max(List<T> items) {
        // TODO: Find maximum
    }
}
```

### Wildcard Usage
```java
/**
 * Understand ? extends and ? super
 */
public class WildcardProblems {
    // Producer extends - read from
    public static double sumOfNumbers(List<? extends Number> numbers) {
        // TODO: Can read but not write
    }
    
    // Consumer super - write to
    public static void addIntegers(List<? super Integer> list) {
        // TODO: Can write but read as Object
    }
}
```

## 3. Functional Interfaces and Lambdas

### Custom Functional Interfaces
```java
/**
 * Create custom functional interfaces for common operations
 */
@FunctionalInterface
public interface TriFunction<T, U, V, R> {
    R apply(T t, U u, V v);
}

@FunctionalInterface
public interface ExceptionThrowingFunction<T, R> {
    R apply(T t) throws Exception;
}
```

### Method References Deep Dive
```java
/**
 * Practice all 4 types of method references
 */
public class MethodReferenceProblems {
    // Static method reference
    Function<String, Integer> parseRef = Integer::parseInt;
    
    // Instance method reference of particular object
    String str = "hello";
    Supplier<String> upperRef = str::toUpperCase;
    
    // Instance method reference of arbitrary object
    Function<String, String> trimRef = String::trim;
    
    // Constructor reference
    Supplier<List<String>> listRef = ArrayList::new;
}
```

## 4. Date-Time API (Java 8+)

### DateTime Manipulations
```java
/**
 * Work with LocalDate, LocalDateTime, ZonedDateTime
 */
public class DateTimeProblems {
    // Calculate days between dates
    public long daysBetween(LocalDate start, LocalDate end) {
        // TODO
    }
    
    // Find next business day (skip weekends)
    public LocalDate nextBusinessDay(LocalDate date) {
        // TODO
    }
    
    // Convert between timezones
    public ZonedDateTime convertTimezone(ZonedDateTime time, String targetZone) {
        // TODO
    }
}
```

## 5. CompletableFuture and Async Programming

### Async Composition
```java
/**
 * Chain multiple async operations
 */
public class AsyncProblems {
    public CompletableFuture<String> fetchUserData(String userId) {
        // TODO: Simulate async fetch
    }
    
    public CompletableFuture<List<String>> fetchMultipleUsers(List<String> userIds) {
        // TODO: Fetch all in parallel, wait for all
    }
    
    public CompletableFuture<String> fetchWithFallback(String url) {
        // TODO: Try primary, fall back to secondary on failure
    }
}
```

### Exception Handling in CompletableFuture
```java
public class AsyncExceptionHandling {
    public CompletableFuture<String> handleExceptions() {
        return CompletableFuture
                .supplyAsync(() -> {
                    // Might throw exception
                })
                .exceptionally(ex -> {
                    // Handle exception
                    return "fallback";
                })
                .thenApply(result -> {
                    // Continue processing
                });
    }
}
```

## 6. Memory Management and JVM Understanding

### Memory Leak Scenarios
```java
/**
 * Identify and fix memory leaks
 */
public class MemoryLeakProblems {
    // Scenario 1: Static collection that grows indefinitely
    private static final List<Object> cache = new ArrayList<>();
    
    public void addToCache(Object obj) {
        cache.add(obj); // Memory leak! Never cleared
    }
    
    // Fix: Use WeakHashMap or bounded cache
}
```

### String Pool Understanding
```java
/**
 * Understand String interning and pool
 */
public class StringPoolProblems {
    public void testStringPool() {
        String s1 = "hello";
        String s2 = "hello";
        String s3 = new String("hello");
        String s4 = s3.intern();
        
        // Predict: s1 == s2? s1 == s3? s1 == s4?
    }
}
```

## 7. Reflection and Annotations

### Runtime Type Inspection
```java
/**
 * Use reflection to inspect and modify objects
 */
public class ReflectionProblems {
    public <T> Map<String, Object> objectToMap(T obj) throws Exception {
        // TODO: Convert any object to Map using reflection
        // Key: field name, Value: field value
    }
    
    public <T> T copyObject(T source) throws Exception {
        // TODO: Deep copy using reflection
    }
}
```

### Custom Annotations
```java
/**
 * Create and process custom annotations
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface Validated {
    int min() default 0;
    int max() default Integer.MAX_VALUE;
}

public class ValidationProcessor {
    public void validate(Object obj) {
        // TODO: Read @Validated annotations and validate fields
    }
}
```

## 8. IO and NIO

### File Operations
```java
/**
 * Practice modern Java IO (NIO.2)
 */
public class FileProblems {
    public List<String> readLargeFile(Path path) throws IOException {
        // TODO: Use Files.lines() for memory-efficient reading
    }
    
    public void copyWithProgress(Path source, Path target) {
        // TODO: Copy file with progress callback
    }
    
    public Map<String, Long> countWordFrequency(Path file) {
        // TODO: Stream-based word count
    }
}
```

### Path Operations
```java
public class PathProblems {
    public Path findFile(Path root, String fileName) {
        // TODO: Recursively search for file
    }
    
    public long getDirectorySize(Path dir) {
        // TODO: Calculate total size of directory
    }
}
```

## 9. Regular Expressions

### Pattern Matching
```java
/**
 * Complex regex patterns
 */
public class RegexProblems {
    public boolean isValidEmail(String email) {
        // TODO: Validate email format
    }
    
    public List<String> extractUrls(String text) {
        // TODO: Extract all URLs from text
    }
    
    public String maskCreditCard(String cardNumber) {
        // TODO: Mask all but last 4 digits
        // 1234-5678-9012-3456 → ****-****-****-3456
    }
}
```

## 10. Microservices Patterns (Spring Boot Integration)

### Circuit Breaker Pattern
```java
/**
 * Implement simple circuit breaker
 */
public class CircuitBreaker {
    private enum State { CLOSED, OPEN, HALF_OPEN }
    private State state = State.CLOSED;
    private int failureCount = 0;
    private final int threshold = 5;
    
    public <T> T execute(Supplier<T> operation) {
        // TODO: Implement circuit breaker logic
    }
}
```

### Retry with Exponential Backoff
```java
/**
 * Retry failed operations with backoff
 */
public class RetryUtil {
    public <T> T executeWithRetry(Supplier<T> operation, 
                                   int maxRetries, 
                                   long initialDelay) {
        // TODO: Implement retry with exponential backoff
    }
}
```

## 11. Data Structures Implementation

### Trie (Prefix Tree)
```java
/**
 * Implement Trie for autocomplete
 */
public class Trie {
    private TrieNode root = new TrieNode();
    
    public void insert(String word) {
        // TODO
    }
    
    public List<String> autocomplete(String prefix) {
        // TODO: Return all words with prefix
    }
}
```

### LFU Cache
```java
/**
 * Implement Least Frequently Used cache
 */
public class LFUCache<K, V> {
    private final int capacity;
    
    public V get(K key) {
        // TODO: Get and increment frequency
    }
    
    public void put(K key, V value) {
        // TODO: Put and evict least frequently used
    }
}
```

## 12. Database Patterns (JDBC)

### Connection Pool
```java
/**
 * Implement database connection pool
 */
public class DBConnectionPool {
    private BlockingQueue<Connection> pool;
    
    public Connection getConnection() throws SQLException {
        // TODO: Get connection from pool or create new
    }
    
    public void releaseConnection(Connection conn) {
        // TODO: Return to pool
    }
}
```

### Transaction Management
```java
/**
 * Implement transaction wrapper
 */
public class TransactionManager {
    public <T> T executeInTransaction(Supplier<T> operation) {
        // TODO: Begin transaction, execute, commit/rollback
    }
}
```

## 13. Testing Patterns

### Test Data Builders
```java
/**
 * Builder pattern for test data
 */
public class UserTestBuilder {
    private String name = "Default Name";
    private int age = 18;
    private String email = "default@test.com";
    
    public UserTestBuilder withName(String name) {
        this.name = name;
        return this;
    }
    
    // More with* methods...
    
    public User build() {
        return new User(name, age, email);
    }
}
```

## How to Add These Problems

1. **Create a new package** under `src/main/java/com/interview/practice/`
2. **Create the problem class** with TODO markers
3. **Create corresponding test class** under `src/test/java/`
4. **Add test cases** with expected inputs/outputs
5. **Update README** with new category
6. **Implement solutions** in separate branch

## Problem Difficulty Levels

- **Level 1 (Beginner)**: Basic operations, single concept
- **Level 2 (Intermediate)**: Multiple concepts, edge cases
- **Level 3 (Advanced)**: Complex scenarios, optimization required
- **Level 4 (Expert)**: System design, multiple patterns combined

## Interview Frequency

Mark problems based on how often they appear:
- ⭐ Rare
- ⭐⭐ Occasional  
- ⭐⭐⭐ Common
- ⭐⭐⭐⭐ Very Common
- ⭐⭐⭐⭐⭐ Almost Always Asked

Example:
- Stream API grouping: ⭐⭐⭐⭐⭐
- Custom HashMap: ⭐⭐⭐
- Reflection: ⭐⭐
- Annotations processing: ⭐

This helps prioritize what to practice first!
