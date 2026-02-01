# Quick Start Guide

## 🚀 Get Started in 5 Minutes

### Step 1: Verify Prerequisites
```bash
java -version   # Should be Java 17+
mvn -version    # Should be Maven 3.6+
```

### Step 2: Navigate to Project
```bash
cd java-practice-suite
```

### Step 3: Run Your First Test
```bash
# Run all tests to see failures
mvn test

# Expected output: Many failures (that's good - problems to solve!)
```

### Step 4: Solve Your First Problem

Open: `src/main/java/com/interview/practice/streams/StreamProblems.java`

Find Problem 1:
```java
public List<String> getHighEarnersNames(List<Employee> employees, double threshold) {
    // TODO: Implement using streams
    throw new UnsupportedOperationException("Not implemented yet");
}
```

Replace with your solution:
```java
public List<String> getHighEarnersNames(List<Employee> employees, double threshold) {
    return employees.stream()
            .filter(e -> e.getSalary() > threshold)
            .map(Employee::getName)
            .map(String::toUpperCase)
            .collect(Collectors.toList());
}
```

### Step 5: Test Your Solution
```bash
mvn test -Dtest=StreamProblemsTest#testGetHighEarnersNames
```

Expected output:
```
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0
```

✅ **Congratulations! You solved your first problem!**

## 📊 Problem Categories Overview

| Category | Problems | Difficulty | Interview Frequency |
|----------|----------|------------|---------------------|
| Stream API | 10 | ⭐⭐⭐ | ⭐⭐⭐⭐⭐ |
| Concurrency | 10 | ⭐⭐⭐⭐ | ⭐⭐⭐⭐ |
| Comparator | 8 | ⭐⭐ | ⭐⭐⭐⭐ |
| Design Patterns | 8 | ⭐⭐⭐ | ⭐⭐⭐⭐⭐ |
| Advanced Java | 10 | ⭐⭐⭐ | ⭐⭐⭐⭐ |

## 🎯 Recommended Learning Path

### Week 1: Stream API (Most Important!)
Day 1-2: Problems 1-4
Day 3-4: Problems 5-7
Day 5-6: Problems 8-10
Day 7: Review and practice

### Week 2: Design Patterns
Day 1-2: Singleton, Factory, Builder
Day 3-4: Observer, Strategy
Day 5-6: Decorator, Adapter, Template
Day 7: Create your own examples

### Week 3: Concurrency
Day 1-2: Thread-safe counter, Blocking queue
Day 3-4: Cache, Thread pool, Rate limiter
Day 5-6: Producer-Consumer, LRU Cache
Day 7: Connection pool and review

### Week 4: Comparator & Advanced Java
Day 1-3: All Comparator problems
Day 4-6: Exception Handling, Optional API
Day 7: Full practice test

## 💡 Practice Tips

### For Each Problem:
1. **Read** the problem statement carefully
2. **Think** about edge cases
3. **Write** your solution
4. **Test** with provided test cases
5. **Review** solution guide (only after attempting!)
6. **Optimize** if needed

### Common Mistakes to Avoid:
- ❌ Looking at solutions too early
- ❌ Not testing edge cases
- ❌ Copying code without understanding
- ❌ Skipping difficult problems

### Best Practices:
- ✅ Write clean, readable code
- ✅ Add comments for complex logic
- ✅ Test edge cases yourself
- ✅ Time yourself (simulate interview pressure)
- ✅ Explain your solution out loud

## 🔧 IDE Setup Tips

### IntelliJ IDEA (Recommended)
```
1. File → Open → Select java-practice-suite folder
2. Wait for Maven import
3. Right-click on StreamProblemsTest → Run
4. Use Ctrl+Shift+F10 to run current test
5. Use Ctrl+Shift+T to navigate between class and test
```

### VS Code
```
1. Install: Java Extension Pack
2. Install: Maven for Java
3. Open folder: java-practice-suite
4. Click on test icon in sidebar
5. Run tests from Test Explorer
```

### Eclipse
```
1. File → Import → Maven → Existing Maven Projects
2. Select java-practice-suite
3. Right-click on test → Run As → JUnit Test
```

## 📈 Track Your Progress

Create a checklist (or use GitHub issues):

```markdown
Stream API:
- [ ] Problem 1: High earners names
- [ ] Problem 2: Employee count by department
- [ ] Problem 3: Second highest salary
- [ ] Problem 4: Average salary by department
- [ ] Problem 5: Partition by seniority
- [ ] Problem 6: Top N highest paid
- [ ] Problem 7: Find duplicates
- [ ] Problem 8: Flatten and sort
- [ ] Problem 9: All earn above threshold
- [ ] Problem 10: Total expense with bonus

Concurrency:
- [ ] Problem 1: Thread-safe counter
- [ ] Problem 2: Bounded blocking queue
- [ ] Problem 3: Read-write cache
- [ ] Problem 4: Thread pool executor
- [ ] Problem 5: Rate limiter
- [ ] Problem 6: Custom barrier
- [ ] Problem 7: Parallel task executor
- [ ] Problem 8: Producer-consumer
- [ ] Problem 9: LRU cache
- [ ] Problem 10: Connection pool

Comparator:
- [ ] Problem 1: Student comparable
- [ ] Problem 2: Employee comparator
- [ ] Problem 3: Product comparators (3 variants)
- [ ] Problem 4: Null-safe comparator
- [ ] Problem 5: Task comparable
- [ ] Problem 6: Reverse chronological
- [ ] Problem 7: Book chained comparator
- [ ] Problem 8: Order processing priority

Design Patterns:
- [ ] Problem 1: Singleton
- [ ] Problem 2: Factory
- [ ] Problem 3: Builder
- [ ] Problem 4: Observer
- [ ] Problem 5: Strategy
- [ ] Problem 6: Decorator
- [ ] Problem 7: Adapter
- [ ] Problem 8: Template Method

Advanced Java:
- [ ] Problem 1-3: Exception handling
- [ ] Problem 4-7: Optional API
- [ ] Problem 8: Functional exception wrapper
- [ ] Problem 9: Multiple optionals
- [ ] Problem 10: Safe navigation
```

## 🎓 Mock Interview Practice

After completing problems, simulate interview conditions:

1. **Pick 3-4 random problems** from different categories
2. **Set timer: 45 minutes**
3. **Code without looking at solutions**
4. **Explain your approach out loud** (record yourself)
5. **Review and optimize**

### Sample Interview Set 1:
- Stream: Find second highest salary
- Concurrency: Implement thread-safe counter
- Design Pattern: Build user with Builder pattern
- Comparator: Sort products by multiple fields

### Sample Interview Set 2:
- Stream: Group by and calculate average
- Concurrency: Producer-consumer pattern
- Design Pattern: Observer for stock market
- Advanced: Optional chaining

## 📚 Additional Resources

- **Documentation**: Check SOLUTIONS.md for detailed explanations
- **More Problems**: See ADDITIONAL_PROBLEMS.md for ideas
- **README**: Full feature documentation in README.md

## 🐛 Troubleshooting

### Tests not compiling?
```bash
mvn clean install
```

### Maven not found?
Download from: https://maven.apache.org/download.cgi

### Java version error?
```bash
# Check version
java -version

# Set JAVA_HOME
export JAVA_HOME=/path/to/java17
```

### IDE not recognizing tests?
```
1. Reimport Maven project
2. Invalidate caches and restart
3. Check JUnit is in classpath
```

## 🎉 Next Steps

1. Complete all Stream API problems (highest priority)
2. Move to Design Patterns (second priority)
3. Master Concurrency (for senior roles)
4. Practice Comparator (common in coding tests)
5. Review Advanced Java (optional API, exceptions)

**Good luck with your SSE interview preparation! 🚀**

Remember: The goal is not just passing tests, but writing code you can explain and defend in an interview!
