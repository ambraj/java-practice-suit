# Solutions Guide - Stream API Problems

This guide provides detailed solutions with explanations. Use this AFTER attempting the problems yourself!

## Problem 1: Get High Earners Names

### Solution:
```java
public List<String> getHighEarnersNames(List<Employee> employees, double threshold) {
    return employees.stream()
            .filter(e -> e.getSalary() > threshold)
            .map(Employee::getName)
            .map(String::toUpperCase)
            .collect(Collectors.toList());
}
```

### Explanation:
1. **filter**: Keep only employees with salary > threshold
2. **map (first)**: Extract names from employees
3. **map (second)**: Convert names to uppercase
4. **collect**: Gather into a List

### Key Concepts:
- Method reference: `Employee::getName` is cleaner than `e -> e.getName()`
- Chaining operations: Each operation returns a new stream
- Terminal operation: `collect` triggers the pipeline execution

---

## Problem 2: Employee Count By Department

### Solution:
```java
public Map<String, Long> getEmployeeCountByDepartment(List<Employee> employees) {
    return employees.stream()
            .collect(Collectors.groupingBy(
                    Employee::getDepartment,
                    Collectors.counting()
            ));
}
```

### Explanation:
1. **groupingBy**: Groups employees by department
2. **counting**: Downstream collector that counts elements in each group

### Alternative Approach:
```java
// Using toMap (less elegant)
return employees.stream()
        .collect(Collectors.toMap(
                Employee::getDepartment,
                e -> 1L,
                Long::sum
        ));
```

### Key Concepts:
- `groupingBy` is the go-to for grouping operations
- Downstream collectors perform operations on grouped elements
- `counting()` returns Long (not Integer)

---

## Problem 3: Second Highest Salary

### Solution:
```java
public Optional<Double> getSecondHighestSalary(List<Employee> employees) {
    return employees.stream()
            .map(Employee::getSalary)
            .distinct()
            .sorted(Comparator.reverseOrder())
            .skip(1)
            .findFirst();
}
```

### Explanation:
1. **map**: Extract salaries
2. **distinct**: Remove duplicates
3. **sorted**: Sort in descending order
4. **skip(1)**: Skip the highest (first) salary
5. **findFirst**: Get the second highest

### Edge Cases Handled:
- Empty list → Empty Optional
- Single employee → Empty Optional
- Duplicate salaries → Distinct handles it

### Common Mistake:
```java
// WRONG - doesn't handle duplicates
.sorted(Comparator.reverseOrder())
.limit(2)  // Gets top 2, but might be duplicates
.skip(1)
```

---

## Problem 4: Average Salary By Department (with minimum employees)

### Solution:
```java
public Map<String, Double> getAverageSalaryByDepartment(
        List<Employee> employees, int minEmployees) {
    return employees.stream()
            .collect(Collectors.groupingBy(
                    Employee::getDepartment,
                    Collectors.averagingDouble(Employee::getSalary)
            ))
            .entrySet().stream()
            .filter(entry -> employees.stream()
                    .filter(e -> e.getDepartment().equals(entry.getKey()))
                    .count() >= minEmployees)
            .collect(Collectors.toMap(
                    Map.Entry::getKey,
                    Map.Entry::getValue
            ));
}
```

### Better Solution:
```java
public Map<String, Double> getAverageSalaryByDepartment(
        List<Employee> employees, int minEmployees) {
    return employees.stream()
            .collect(Collectors.groupingBy(Employee::getDepartment))
            .entrySet().stream()
            .filter(entry -> entry.getValue().size() >= minEmployees)
            .collect(Collectors.toMap(
                    Map.Entry::getKey,
                    entry -> entry.getValue().stream()
                            .mapToDouble(Employee::getSalary)
                            .average()
                            .orElse(0.0)
            ));
}
```

### Key Concepts:
- Two-step process: group first, then filter
- `averagingDouble` for precise average calculation
- Stream on Map entries for filtering

---

## Problem 5: Partition By Seniority

### Solution:
```java
public Map<Boolean, List<Employee>> partitionBySeniority(List<Employee> employees) {
    return employees.stream()
            .collect(Collectors.partitioningBy(e -> e.getAge() >= 30));
}
```

### Explanation:
- `partitioningBy`: Special case of grouping with Boolean key
- True = seniors (age >= 30)
- False = juniors (age < 30)

### When to Use partitioningBy vs groupingBy:
- **partitioningBy**: When you have exactly 2 groups (Boolean condition)
- **groupingBy**: When you have multiple groups

---

## Problem 6: Top N Highest Paid

### Solution:
```java
public List<Employee> getTopNHighestPaid(List<Employee> employees, int n) {
    return employees.stream()
            .sorted(Comparator.comparing(Employee::getSalary).reversed())
            .limit(n)
            .collect(Collectors.toList());
}
```

### Alternative (for very large lists):
```java
// More efficient for large datasets
public List<Employee> getTopNHighestPaid(List<Employee> employees, int n) {
    return employees.stream()
            .collect(Collectors.collectingAndThen(
                    Collectors.toCollection(() -> 
                            new PriorityQueue<>(
                                    Comparator.comparing(Employee::getSalary).reversed()
                            )),
                    pq -> pq.stream().limit(n).collect(Collectors.toList())
            ));
}
```

### Performance Note:
- `sorted()` has O(n log n) complexity
- For very large lists with small n, consider using partial sort
- `limit(n)` is a short-circuiting operation

---

## Problem 7: Find Duplicate Names

### Solution:
```java
public Set<String> findDuplicateNames(List<Employee> employees) {
    return employees.stream()
            .collect(Collectors.groupingBy(
                    Employee::getName,
                    Collectors.counting()
            ))
            .entrySet().stream()
            .filter(entry -> entry.getValue() > 1)
            .map(Map.Entry::getKey)
            .collect(Collectors.toSet());
}
```

### Alternative (More Efficient):
```java
public Set<String> findDuplicateNames(List<Employee> employees) {
    Set<String> seen = new HashSet<>();
    return employees.stream()
            .map(Employee::getName)
            .filter(name -> !seen.add(name))
            .collect(Collectors.toSet());
}
```

### Explanation of Alternative:
- `Set.add()` returns false if element already exists
- `!seen.add(name)` is true only for duplicates
- More efficient: single pass instead of two

---

## Problem 8: Flatten And Sort

### Solution:
```java
public List<Employee> flattenAndSort(List<Department> departments) {
    return departments.stream()
            .flatMap(dept -> dept.getEmployees().stream())
            .sorted(Comparator.comparing(Employee::getName))
            .collect(Collectors.toList());
}
```

### Explanation:
- **flatMap**: Converts Stream<Department> to Stream<Employee>
- Flattens the nested structure
- Then sort by name

### Visual Representation:
```
Department1 [Alice, Bob]    →    [Alice, Bob, Charlie, David]
Department2 [Charlie, David]     (sorted by name)
```

---

## Problem 9: All Earn Above Threshold

### Solution:
```java
public boolean allEarnAboveThreshold(
        List<Employee> employees, String department, double threshold) {
    return employees.stream()
            .filter(e -> e.getDepartment().equals(department))
            .allMatch(e -> e.getSalary() > threshold);
}
```

### Key Points:
- `allMatch`: Returns true if ALL elements satisfy condition
- Short-circuiting: Stops as soon as false is found
- Returns true for empty stream!

### Related Methods:
- `anyMatch`: At least one matches
- `noneMatch`: None match
- All are short-circuiting

---

## Problem 10: Total Expense With Bonus

### Solution:
```java
public double calculateTotalExpenseWithBonus(List<Employee> employees) {
    return employees.stream()
            .mapToDouble(e -> {
                double salary = e.getSalary();
                double bonus = salary > 50000 ? salary * 0.10 : salary * 0.05;
                return salary + bonus;
            })
            .sum();
}
```

### Alternative Using reduce:
```java
public double calculateTotalExpenseWithBonus(List<Employee> employees) {
    return employees.stream()
            .map(e -> {
                double salary = e.getSalary();
                return salary > 50000 ? salary * 1.10 : salary * 1.05;
            })
            .reduce(0.0, Double::sum);
}
```

### Key Concepts:
- `mapToDouble`: Primitive stream for better performance
- `sum()`: Terminal operation for primitive streams
- Business logic in lambda

---

## Common Stream API Patterns

### 1. Filtering and Collecting
```java
list.stream()
    .filter(predicate)
    .collect(Collectors.toList());
```

### 2. Mapping and Collecting
```java
list.stream()
    .map(function)
    .collect(Collectors.toList());
```

### 3. Group By
```java
list.stream()
    .collect(Collectors.groupingBy(classifier));
```

### 4. Group By with Downstream
```java
list.stream()
    .collect(Collectors.groupingBy(
        classifier,
        downstreamCollector
    ));
```

### 5. Partition (Two Groups)
```java
list.stream()
    .collect(Collectors.partitioningBy(predicate));
```

### 6. Find First/Any
```java
list.stream()
    .filter(predicate)
    .findFirst(); // or findAny()
```

### 7. Reduce
```java
list.stream()
    .reduce(identity, accumulator);
```

## Performance Tips

1. **Use Primitive Streams When Possible**
   ```java
   // GOOD
   .mapToInt(Employee::getAge)
   // AVOID
   .map(Employee::getAge)
   ```

2. **Parallel Streams for Large Datasets**
   ```java
   list.parallelStream()
       .filter(predicate)
       .collect(Collectors.toList());
   ```

3. **Short-Circuit Operations**
   - `findFirst()`, `findAny()`
   - `anyMatch()`, `allMatch()`, `noneMatch()`
   - `limit(n)`

4. **Avoid Multiple Passes**
   ```java
   // AVOID
   long count = list.stream().filter(p).count();
   List<T> filtered = list.stream().filter(p).collect(...);
   
   // BETTER
   List<T> filtered = list.stream().filter(p).collect(...);
   long count = filtered.size();
   ```

## Interview Tips

1. **Know Your Collectors**
   - `toList()`, `toSet()`, `toMap()`
   - `groupingBy()`, `partitioningBy()`
   - `joining()`, `counting()`
   - `averagingDouble()`, `summingInt()`

2. **Understand Stream Laziness**
   - Intermediate operations are lazy
   - Terminal operations trigger execution

3. **Handle Edge Cases**
   - Empty streams
   - Null values (use filter first)
   - Duplicate values

4. **Method References vs Lambdas**
   - Use method references when possible
   - Makes code more readable
   - Example: `Employee::getName` vs `e -> e.getName()`

5. **Common Interview Questions**
   - "Find the nth highest value"
   - "Group by X and calculate Y"
   - "Flatten nested structures"
   - "Find duplicates"
   - "Partition data"
