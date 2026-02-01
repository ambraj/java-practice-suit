package com.interview.practice.streams;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;


@DisplayName("Stream API Problems Test Suite")
class StreamProblemsTest {

    private StreamProblems solution;
    private List<Employee> employees;

    @BeforeEach
    void setUp() {
        solution = new StreamProblems();
        employees = Arrays.asList(
                new Employee("Alice", 28, "Engineering", 75000),
                new Employee("Bob", 35, "Engineering", 85000),
                new Employee("Charlie", 42, "Engineering", 95000),
                new Employee("David", 25, "Sales", 45000),
                new Employee("Eve", 30, "Sales", 55000),
                new Employee("Frank", 38, "Sales", 65000),
                new Employee("Grace", 29, "HR", 50000),
                new Employee("Henry", 45, "HR", 70000),
                new Employee("Alice", 32, "Marketing", 60000),
                new Employee("Jack", 27, "Marketing", 52000)
        );
    }

    @Test
    @DisplayName("Test 1: Get high earners names")
    void testGetHighEarnersNames() {
        List<String> result = solution.getHighEarnersNames(employees, 60000);
        
        assertThat(result)
                .hasSize(6)
                .containsExactlyInAnyOrder("ALICE", "BOB", "CHARLIE", "FRANK", "GRACE", "HENRY");
    }

    @Test
    @DisplayName("Test 1: Get high earners names - edge case empty result")
    void testGetHighEarnersNames_NoMatch() {
        List<String> result = solution.getHighEarnersNames(employees, 100000);
        
        assertThat(result).isEmpty();
    }

    @Test
    @DisplayName("Test 2: Employee count by department")
    void testGetEmployeeCountByDepartment() {
        Map<String, Long> result = solution.getEmployeeCountByDepartment(employees);
        
        assertThat(result)
                .hasSize(4)
                .containsEntry("Engineering", 3L)
                .containsEntry("Sales", 3L)
                .containsEntry("HR", 2L)
                .containsEntry("Marketing", 2L);
    }

    @Test
    @DisplayName("Test 3: Second highest salary")
    void testGetSecondHighestSalary() {
        Optional<Double> result = solution.getSecondHighestSalary(employees);
        
        assertThat(result)
                .isPresent()
                .hasValue(85000.0);
    }

    @Test
    @DisplayName("Test 3: Second highest salary - edge case single employee")
    void testGetSecondHighestSalary_NotEnoughEmployees() {
        List<Employee> singleEmployee = Arrays.asList(
                new Employee("Alice", 28, "Engineering", 75000)
        );
        
        Optional<Double> result = solution.getSecondHighestSalary(singleEmployee);
        
        assertThat(result).isEmpty();
    }

    @Test
    @DisplayName("Test 4: Average salary by department with minimum employees")
    void testGetAverageSalaryByDepartment() {
        Map<String, Double> result = solution.getAverageSalaryByDepartment(employees, 2);
        
        assertThat(result)
                .hasSize(4)
                .containsEntry("Engineering", 85000.0)
                .containsEntry("Sales", 55000.0)
                .containsEntry("HR", 60000.0)
                .containsEntry("Marketing", 56000.0);
    }

    @Test
    @DisplayName("Test 4: Average salary - filter out small departments")
    void testGetAverageSalaryByDepartment_FilterSmall() {
        Map<String, Double> result = solution.getAverageSalaryByDepartment(employees, 3);
        
        assertThat(result)
                .hasSize(2)
                .containsEntry("Engineering", 85000.0)
                .containsEntry("Sales", 55000.0)
                .doesNotContainKey("HR")
                .doesNotContainKey("Marketing");
    }

    @Test
    @DisplayName("Test 5: Partition by seniority")
    void testPartitionBySeniority() {
        Map<Boolean, List<Employee>> result = solution.partitionBySeniority(employees);
        
        assertThat(result.get(false)).hasSize(4); // Juniors (age < 30)
        assertThat(result.get(true)).hasSize(6);  // Seniors (age >= 30)
    }

    @Test
    @DisplayName("Test 6: Top N highest paid")
    void testGetTopNHighestPaid() {
        List<Employee> result = solution.getTopNHighestPaid(employees, 3);
        
        assertThat(result)
                .hasSize(3)
                .extracting(Employee::getSalary)
                .containsExactly(95000.0, 85000.0, 75000.0);
    }

    @Test
    @DisplayName("Test 6: Top N highest paid - N larger than list")
    void testGetTopNHighestPaid_NLargerThanList() {
        List<Employee> result = solution.getTopNHighestPaid(employees, 20);
        
        assertThat(result).hasSize(10);
    }

    @Test
    @DisplayName("Test 7: Find duplicate names")
    void testFindDuplicateNames() {
        Set<String> result = solution.findDuplicateNames(employees);
        
        assertThat(result)
                .hasSize(1)
                .containsExactly("Alice");
    }

    @Test
    @DisplayName("Test 7: Find duplicate names - no duplicates")
    void testFindDuplicateNames_NoDuplicates() {
        List<Employee> uniqueNames = Arrays.asList(
                new Employee("Alice", 28, "Engineering", 75000),
                new Employee("Bob", 35, "Engineering", 85000)
        );
        
        Set<String> result = solution.findDuplicateNames(uniqueNames);
        
        assertThat(result).isEmpty();
    }

    @Test
    @DisplayName("Test 8: Flatten and sort departments")
    void testFlattenAndSort() {
        List<Department> departments = Arrays.asList(
                new Department("Engineering", Arrays.asList(
                        new Employee("Charlie", 42, "Engineering", 95000),
                        new Employee("Alice", 28, "Engineering", 75000)
                )),
                new Department("Sales", Arrays.asList(
                        new Employee("Bob", 35, "Sales", 85000),
                        new Employee("David", 25, "Sales", 45000)
                ))
        );
        
        List<Employee> result = solution.flattenAndSort(departments);
        
        assertThat(result)
                .hasSize(4)
                .extracting(Employee::getName)
                .containsExactly("Alice", "Bob", "Charlie", "David");
    }

    @Test
    @DisplayName("Test 9: All earn above threshold")
    void testAllEarnAboveThreshold() {
        boolean result = solution.allEarnAboveThreshold(employees, "Engineering", 70000);
        
        assertThat(result).isTrue();
    }

    @Test
    @DisplayName("Test 9: All earn above threshold - false case")
    void testAllEarnAboveThreshold_False() {
        boolean result = solution.allEarnAboveThreshold(employees, "Sales", 50000);
        
        assertThat(result).isFalse();
    }

    @Test
    @DisplayName("Test 10: Calculate total expense with bonus")
    void testCalculateTotalExpenseWithBonus() {
        // Engineering: 75000*1.10 + 85000*1.10 + 95000*1.10 = 280500
        // Sales: 45000*1.05 + 55000*1.10 + 65000*1.10 = 173250
        // HR: 50000*1.10 + 70000*1.10 = 132000
        // Marketing: 60000*1.10 + 52000*1.10 = 123200
        // Total = 708950
        
        double result = solution.calculateTotalExpenseWithBonus(employees);
        
        assertThat(result).isCloseTo(708950.0, within(0.01));
    }

    @Test
    @DisplayName("Test 10: Calculate total expense - empty list")
    void testCalculateTotalExpenseWithBonus_EmptyList() {
        double result = solution.calculateTotalExpenseWithBonus(Collections.emptyList());
        
        assertThat(result).isEqualTo(0.0);
    }
}
