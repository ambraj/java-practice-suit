package com.interview.practice.streams;

import java.util.*;
import java.util.stream.*;

/**
 * Stream API Practice Problems
 * Complete each method using Java 8+ Stream API
 * DO NOT use traditional loops (for, while, do-while)
 */
public class StreamProblems {

    /**
     * Problem 1: Find all employees with salary > threshold and return their names in uppercase
     * 
     * @param employees list of employees
     * @param threshold salary threshold
     * @return list of names in uppercase
     */
    public List<String> getHighEarnersNames(List<Employee> employees, double threshold) {
        // TODO: Implement using streams
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Problem 2: Group employees by department and get count per department
     * 
     * @param employees list of employees
     * @return map of department to count
     */
    public Map<String, Long> getEmployeeCountByDepartment(List<Employee> employees) {
        // TODO: Implement using streams
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Problem 3: Find the second highest salary
     * 
     * @param employees list of employees
     * @return second highest salary or empty if not found
     */
    public Optional<Double> getSecondHighestSalary(List<Employee> employees) {
        // TODO: Implement using streams
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Problem 4: Get average salary by department, only for departments with > minEmployees
     * 
     * @param employees list of employees
     * @param minEmployees minimum employee count
     * @return map of department to average salary
     */
    public Map<String, Double> getAverageSalaryByDepartment(List<Employee> employees, int minEmployees) {
        // TODO: Implement using streams
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Problem 5: Partition employees into juniors (age < 30) and seniors (age >= 30)
     * 
     * @param employees list of employees
     * @return map with true for seniors, false for juniors
     */
    public Map<Boolean, List<Employee>> partitionBySeniority(List<Employee> employees) {
        // TODO: Implement using streams
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Problem 6: Get top N highest paid employees
     * 
     * @param employees list of employees
     * @param n number of employees
     * @return list of top N employees by salary
     */
    public List<Employee> getTopNHighestPaid(List<Employee> employees, int n) {
        // TODO: Implement using streams
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Problem 7: Find all duplicate names in the list
     * 
     * @param employees list of employees
     * @return set of duplicate names
     */
    public Set<String> findDuplicateNames(List<Employee> employees) {
        // TODO: Implement using streams
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Problem 8: Flatten list of departments to all employees and return sorted by name
     * 
     * @param departments list of departments containing employees
     * @return sorted list of all employees
     */
    public List<Employee> flattenAndSort(List<Department> departments) {
        // TODO: Implement using streams
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Problem 9: Check if all employees in a department earn above threshold
     * 
     * @param employees list of employees
     * @param department department name
     * @param threshold salary threshold
     * @return true if all employees in department earn above threshold
     */
    public boolean allEarnAboveThreshold(List<Employee> employees, String department, double threshold) {
        // TODO: Implement using streams
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Problem 10: Custom reduction - calculate total salary expense with bonus
     * Bonus = 10% for salary > 50000, 5% otherwise
     * 
     * @param employees list of employees
     * @return total salary expense including bonus
     */
    public double calculateTotalExpenseWithBonus(List<Employee> employees) {
        // TODO: Implement using streams
        throw new UnsupportedOperationException("Not implemented yet");
    }
}

// Supporting classes
class Employee {
    private String name;
    private int age;
    private String department;
    private double salary;

    public Employee(String name, int age, String department, double salary) {
        this.name = name;
        this.age = age;
        this.department = department;
        this.salary = salary;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public String getDepartment() { return department; }
    public double getSalary() { return salary; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return age == employee.age &&
                Double.compare(employee.salary, salary) == 0 &&
                Objects.equals(name, employee.name) &&
                Objects.equals(department, employee.department);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age, department, salary);
    }

    @Override
    public String toString() {
        return "Employee{name='" + name + "', age=" + age + ", dept='" + department + "', salary=" + salary + "}";
    }
}

class Department {
    private String name;
    private List<Employee> employees;

    public Department(String name, List<Employee> employees) {
        this.name = name;
        this.employees = employees;
    }

    public String getName() { return name; }
    public List<Employee> getEmployees() { return employees; }
}
