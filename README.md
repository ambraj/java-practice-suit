# Java SSE Interview Practice Suite

A comprehensive coding practice suite for Java Senior Software Engineer interviews, featuring problems you can't practice on LeetCode!

## 🎯 Features

Unlike LeetCode, this suite focuses on:
- ✅ **Stream API** - Advanced Java 8+ functional programming
- ✅ **Multithreading** - Concurrency, synchronization, thread-safety
- ✅ **Comparable/Comparator** - Custom sorting and comparison logic
- ✅ **Design Patterns** - Gang of Four patterns with practical examples
- ✅ **Exception Handling** - Custom exceptions and error handling
- ✅ **Java Collections** - Advanced collection operations
- ✅ **Generics** - Type-safe generic implementations
- ✅ **JVM & Memory** - Understanding JVM internals

Each problem has:
- Clear problem statement
- Multiple test cases (edge cases included)
- Expected input/output
- Pass/fail validation like LeetCode

## 🚀 Quick Start

### Prerequisites
- Java 17 or higher
- Maven 3.6+

### Setup
```bash
# Clone or download the project
cd java-practice-suite

# Run all tests
mvn clean test

# Run specific test class
mvn test -Dtest=StreamProblemsTest

# Run tests with detailed output
mvn test -Dtest=StreamProblemsTest -Dorg.slf4j.simpleLogger.defaultLogLevel=debug
```

## 📚 Problem Categories

### 1. Stream API (10 problems)
**Location:** `src/main/java/com/interview/practice/streams/StreamProblems.java`

Problems include:
- Filtering and mapping with complex conditions
- Grouping and partitioning
- Finding nth highest/lowest values
- Flattening nested structures
- Custom reductions
- Duplicate detection
- Multi-level aggregations

**Run tests:**
```bash
mvn test -Dtest=StreamProblemsTest
```

**Expected output:**
```
[INFO] Tests run: 18, Failures: 0, Errors: 0, Skipped: 0
```

### 2. Multithreading & Concurrency (10 problems)
**Location:** `src/main/java/com/interview/practice/concurrency/ConcurrencyProblems.java`

Problems include:
- Thread-safe counter
- Bounded blocking queue
- Read-write cache
- Thread pool executor
- Rate limiter
- Custom barrier
- Producer-consumer pattern
- LRU cache (thread-safe)
- Connection pool
- Parallel task executor

**Run tests:**
```bash
mvn test -Dtest=ConcurrencyProblemsTest
```

### 3. Comparable & Comparator (8 problems)
**Location:** `src/main/java/com/interview/practice/sorting/ComparatorProblems.java`

Problems include:
- Multi-field sorting (ascending/descending)
- Custom comparison logic
- Null-safe comparators
- Chained comparators
- TreeSet ordering
- Reverse ordering
- Business logic based sorting

**Run tests:**
```bash
mvn test -Dtest=ComparatorProblemsTest
```

### 4. Design Patterns (8 problems)
**Location:** `src/main/java/com/interview/practice/patterns/DesignPatternProblems.java`

Patterns covered:
- Singleton (thread-safe)
- Factory
- Builder
- Observer
- Strategy
- Decorator
- Adapter
- Template Method

**Run tests:**
```bash
mvn test -Dtest=DesignPatternProblemsTest
```

## 🎓 How to Practice

### Step 1: Pick a problem
Open the problem file (e.g., `StreamProblems.java`) and choose a method marked with `TODO`.

### Step 2: Implement your solution
Replace the `throw new UnsupportedOperationException("Not implemented yet");` with your implementation.

Example:
```java
public List<String> getHighEarnersNames(List<Employee> employees, double threshold) {
    return employees.stream()
            .filter(e -> e.getSalary() > threshold)
            .map(Employee::getName)
            .map(String::toUpperCase)
            .collect(Collectors.toList());
}
```

### Step 3: Run the tests
```bash
mvn test -Dtest=StreamProblemsTest#testGetHighEarnersNames
```

### Step 4: Check results
- ✅ **PASSED** - Your solution is correct!
- ❌ **FAILED** - Review the error and try again

## 💡 Tips for Success

### For Stream API Problems:
- Don't use loops (for, while, do-while)
- Use method references when possible
- Chain operations efficiently
- Remember terminal vs intermediate operations

### For Concurrency Problems:
- Think about race conditions
- Use appropriate synchronization
- Consider atomic operations
- Test with multiple threads
- Watch for deadlocks

### For Comparator Problems:
- Handle null values properly
- Use `Comparator.comparing()` chains
- Remember natural ordering conventions
- Test edge cases (empty lists, single element)

### For Design Patterns:
- Follow SOLID principles
- Ensure thread-safety where needed
- Write clean, maintainable code
- Think about extensibility

## 🔧 IDE Setup

### IntelliJ IDEA
1. Import as Maven project
2. Right-click on test class → Run
3. View test results in test runner
4. Use coverage tool to see untested code

### Eclipse
1. Import as existing Maven project
2. Right-click on test → Run As → JUnit Test
3. View results in JUnit view

### VS Code
1. Install Java Extension Pack
2. Install Maven for Java
3. Use Test Explorer to run tests

## 📊 Progress Tracking

Create a checklist to track your progress:

```
Stream API:
[ ] Problem 1: High earners names
[ ] Problem 2: Employee count by department
[ ] Problem 3: Second highest salary
[ ] Problem 4: Average salary by department
[ ] Problem 5: Partition by seniority
[ ] Problem 6: Top N highest paid
[ ] Problem 7: Find duplicates
[ ] Problem 8: Flatten and sort
[ ] Problem 9: All earn above threshold
[ ] Problem 10: Total expense with bonus

Concurrency:
[ ] Problem 1: Thread-safe counter
[ ] Problem 2: Bounded blocking queue
... and so on
```

## 🎯 Interview Tips

### Common Questions Based on These Topics:

1. **Stream API:**
   - "Write a stream to find the 3rd highest salary"
   - "Group employees by department and calculate average"
   - "How would you handle parallel streams?"

2. **Concurrency:**
   - "Implement a thread-safe cache"
   - "Explain happens-before relationship"
   - "What's the difference between synchronized and ReentrantLock?"

3. **Comparator:**
   - "Sort products by multiple fields"
   - "Handle null values in comparisons"
   - "Implement natural ordering for custom objects"

4. **Design Patterns:**
   - "When would you use Factory vs Builder?"
   - "Implement Observer pattern for event notification"
   - "What's the difference between Decorator and Proxy?"

## 📝 Additional Practice Ideas

### Topics you can add to this suite:

1. **Exception Handling**
   - Custom exceptions
   - Try-with-resources
   - Exception chaining
   - Suppressed exceptions

2. **Java Collections**
   - Custom HashMap implementation
   - LinkedHashMap LRU cache
   - PriorityQueue operations
   - Collections utilities

3. **Generics**
   - Bounded type parameters
   - Wildcard usage (?, extends, super)
   - Generic methods
   - Type erasure understanding

4. **Optional & Functional Interfaces**
   - Optional chains
   - Custom functional interfaces
   - Method references
   - Lambda expressions

5. **JVM & Performance**
   - Memory leak scenarios
   - GC understanding
   - String pool
   - Immutability benefits

## 🤝 Contributing

Feel free to add more problems! Follow this structure:
1. Add problem in `src/main/java`
2. Add corresponding test in `src/test/java`
3. Include at least 3 test cases per problem
4. Update README with problem description

## 📖 Resources

- [Java 17 Documentation](https://docs.oracle.com/en/java/javase/17/)
- [Effective Java by Joshua Bloch](https://www.oreilly.com/library/view/effective-java/9780134686097/)
- [Java Concurrency in Practice](https://jcip.net/)
- [Design Patterns: Elements of Reusable Object-Oriented Software](https://en.wikipedia.org/wiki/Design_Patterns)

## ⚡ Performance Benchmarking

You can add JMH for benchmarking:
```xml
<dependency>
    <groupId>org.openjdk.jmh</groupId>
    <artifactId>jmh-core</artifactId>
    <version>1.37</version>
</dependency>
```

## 🐛 Troubleshooting

### Tests not running?
```bash
mvn clean install
mvn test
```

### Java version issues?
Check your JAVA_HOME:
```bash
echo $JAVA_HOME
java -version
```

### Maven not found?
Download from [Maven Official Site](https://maven.apache.org/download.cgi)

## 📄 License

Free to use for interview preparation and learning purposes.

---

**Good luck with your interviews! 🚀**

Remember: The goal is not just to pass tests, but to write clean, maintainable, and efficient code that you can explain during interviews.
