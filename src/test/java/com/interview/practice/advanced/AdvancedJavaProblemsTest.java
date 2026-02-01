package com.interview.practice.advanced;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;


@DisplayName("Advanced Java Problems Test Suite")
class AdvancedJavaProblemsTest {

    // ==================== EXCEPTION HANDLING TESTS ====================
    
    @Test
    @DisplayName("Test 1: Custom exception with details")
    void testCustomException() {
        AdvancedJavaProblems.InsufficientFundsException ex = 
                new AdvancedJavaProblems.InsufficientFundsException(100.0, 150.0);
        
        assertThat(ex.getAvailableBalance()).isEqualTo(100.0);
        assertThat(ex.getRequestedAmount()).isEqualTo(150.0);
        assertThat(ex.getMessage()).contains("100.00").contains("150.00");
    }

    @Test
    @DisplayName("Test 2: Try-with-resources - single resource")
    void testTryWithResources_Single() throws Exception {
        AdvancedJavaProblems.ResourceManager resource = 
                new AdvancedJavaProblems.ResourceManager("test.txt");
        
        try (resource) {
            assertThat(resource.isOpen()).isTrue();
            String data = resource.read();
            assertThat(data).contains("test.txt");
        }
        
        assertThat(resource.isOpen()).isFalse();
    }

    @Test
    @DisplayName("Test 2: Try-with-resources - multiple resources")
    void testTryWithResources_Multiple() {
        List<String> resourceNames = Arrays.asList("file1.txt", "file2.txt", "file3.txt");
        
        String result = AdvancedJavaProblems.readFromMultipleResources(resourceNames);
        
        assertThat(result)
                .contains("file1.txt")
                .contains("file2.txt")
                .contains("file3.txt");
    }

    // ==================== OPTIONAL TESTS ====================
    
    @Test
    @DisplayName("Test 4: Optional - find by ID")
    void testOptional_FindById() {
        AdvancedJavaProblems.UserService service = new AdvancedJavaProblems.UserService();
        
        Optional<AdvancedJavaProblems.User> user = service.findById("user1");
        assertThat(user).isPresent();
        assertThat(user.get().getName()).isEqualTo("Alice");
        
        Optional<AdvancedJavaProblems.User> notFound = service.findById("user999");
        assertThat(notFound).isEmpty();
    }

    @Test
    @DisplayName("Test 4: Optional - get email or default")
    void testOptional_GetEmailOrDefault() {
        AdvancedJavaProblems.UserService service = new AdvancedJavaProblems.UserService();
        
        String email1 = service.getUserEmail("user1", "default@example.com");
        assertThat(email1).isEqualTo("alice@example.com");
        
        String email2 = service.getUserEmail("user2", "default@example.com");
        assertThat(email2).isEqualTo("default@example.com");
        
        String email3 = service.getUserEmail("user999", "default@example.com");
        assertThat(email3).isEqualTo("default@example.com");
    }

    @Test
    @DisplayName("Test 4: Optional - get uppercase email")
    void testOptional_GetUppercaseEmail() {
        AdvancedJavaProblems.UserService service = new AdvancedJavaProblems.UserService();
        
        Optional<String> email1 = service.getUppercaseEmail("user1");
        assertThat(email1).isPresent().hasValue("ALICE@EXAMPLE.COM");
        
        Optional<String> email2 = service.getUppercaseEmail("user2");
        assertThat(email2).isEmpty();
    }

    @Test
    @DisplayName("Test 5: Optional in streams - find first high value order")
    void testOptional_FindFirstHighValueOrder() {
        AdvancedJavaProblems.OrderService service = new AdvancedJavaProblems.OrderService();
        
        List<AdvancedJavaProblems.Order> orders = Arrays.asList(
                new AdvancedJavaProblems.Order("O1", 50.0),
                new AdvancedJavaProblems.Order("O2", 150.0),
                new AdvancedJavaProblems.Order("O3", 200.0)
        );
        
        Optional<AdvancedJavaProblems.Order> order = service.findFirstHighValueOrder(orders, 100.0);
        assertThat(order).isPresent();
        assertThat(order.get().getId()).isEqualTo("O2");
    }

    @Test
    @DisplayName("Test 5: Optional - get total or zero")
    void testOptional_GetTotalOrZero() {
        AdvancedJavaProblems.OrderService service = new AdvancedJavaProblems.OrderService();
        
        List<AdvancedJavaProblems.Order> orders = Arrays.asList(
                new AdvancedJavaProblems.Order("O1", 50.0),
                new AdvancedJavaProblems.Order("O2", 150.0),
                new AdvancedJavaProblems.Order("O3", 200.0)
        );
        
        double total = service.getTotalOrZero(orders);
        assertThat(total).isEqualTo(400.0);
        
        double emptyTotal = service.getTotalOrZero(Collections.emptyList());
        assertThat(emptyTotal).isEqualTo(0.0);
    }

    @Test
    @DisplayName("Test 5: Optional - find and apply discount")
    void testOptional_FindAndApplyDiscount() {
        AdvancedJavaProblems.OrderService service = new AdvancedJavaProblems.OrderService();
        
        List<AdvancedJavaProblems.Order> orders = Arrays.asList(
                new AdvancedJavaProblems.Order("O1", 100.0),
                new AdvancedJavaProblems.Order("O2", 200.0)
        );
        
        Optional<AdvancedJavaProblems.Order> discounted = 
                service.findAndApplyDiscount(orders, "O1", 10.0);
        
        assertThat(discounted).isPresent();
        assertThat(discounted.get().getAmount()).isEqualTo(90.0);
        
        Optional<AdvancedJavaProblems.Order> notFound = 
                service.findAndApplyDiscount(orders, "O999", 10.0);
        
        assertThat(notFound).isEmpty();
    }

    @Test
    @DisplayName("Test 7: Optional - validate and process")
    void testOptional_ValidateAndProcess() {
        AdvancedJavaProblems.UserService userService = new AdvancedJavaProblems.UserService();
        AdvancedJavaProblems.ValidationService validationService = 
                new AdvancedJavaProblems.ValidationService();
        
        Optional<AdvancedJavaProblems.User> valid = 
                validationService.validateAndProcess("user1", userService);
        
        assertThat(valid).isPresent();
    }

    @Test
    @DisplayName("Test 7: Optional - execute if user has email")
    void testOptional_ExecuteIfUserHasEmail() {
        AdvancedJavaProblems.UserService userService = new AdvancedJavaProblems.UserService();
        AdvancedJavaProblems.ValidationService validationService = 
                new AdvancedJavaProblems.ValidationService();
        
        List<String> emails = new ArrayList<>();
        
        validationService.executeIfUserHasEmail("user1", userService, emails::add);
        assertThat(emails).hasSize(1).contains("alice@example.com");
        
        validationService.executeIfUserHasEmail("user2", userService, emails::add);
        assertThat(emails).hasSize(1); // No email added for user2
    }

    @Test
    @DisplayName("Test 8: Unchecked exception wrapper")
    void testUnchecked_Wrapper() {
        List<String> inputs = Arrays.asList("valid1", "valid2", "valid3");
        
        List<String> results = AdvancedJavaProblems.processWithExceptions(inputs);
        
        assertThat(results).hasSize(3);
    }

    @Test
    @DisplayName("Test 9: Combine two optionals")
    void testOptional_Combine() {
        AdvancedJavaProblems.CompositeService service = 
                new AdvancedJavaProblems.CompositeService();
        
        Optional<Integer> opt1 = Optional.of(5);
        Optional<Integer> opt2 = Optional.of(10);
        
        Optional<Integer> result = service.combineOptionals(opt1, opt2, Integer::sum);
        
        assertThat(result).isPresent().hasValue(15);
        
        Optional<Integer> empty = service.combineOptionals(
                Optional.empty(), opt2, Integer::sum);
        
        assertThat(empty).isEmpty();
    }

    @Test
    @DisplayName("Test 9: Find first present optional")
    void testOptional_FindFirstPresent() {
        AdvancedJavaProblems.CompositeService service = 
                new AdvancedJavaProblems.CompositeService();
        
        List<Optional<String>> optionals = Arrays.asList(
                Optional.empty(),
                Optional.empty(),
                Optional.of("first"),
                Optional.of("second")
        );
        
        Optional<String> result = service.findFirstPresent(optionals);
        
        assertThat(result).isPresent().hasValue("first");
    }

    @Test
    @DisplayName("Test 10: Safe navigation with Optional")
    void testOptional_SafeNavigation() {
        AdvancedJavaProblems.AddressService service = new AdvancedJavaProblems.AddressService();
        
        AdvancedJavaProblems.Address address = 
                new AdvancedJavaProblems.Address("123 Main St", "New York", "10001");
        AdvancedJavaProblems.Person person = 
                new AdvancedJavaProblems.Person("John", address);
        
        Optional<String> city = service.getCity(person);
        assertThat(city).isPresent().hasValue("New York");
        
        // Person with no address
        AdvancedJavaProblems.Person personNoAddress = 
                new AdvancedJavaProblems.Person("Jane", null);
        
        Optional<String> noCity = service.getCity(personNoAddress);
        assertThat(noCity).isEmpty();
    }

    @Test
    @DisplayName("Test 10: Get city or default")
    void testOptional_GetCityOrDefault() {
        AdvancedJavaProblems.AddressService service = new AdvancedJavaProblems.AddressService();
        
        AdvancedJavaProblems.Address address = 
                new AdvancedJavaProblems.Address("123 Main St", "Boston", "02101");
        AdvancedJavaProblems.Person person = 
                new AdvancedJavaProblems.Person("John", address);
        
        String city = service.getCityOrDefault(person, "Unknown");
        assertThat(city).isEqualTo("Boston");
        
        AdvancedJavaProblems.Person personNoAddress = 
                new AdvancedJavaProblems.Person("Jane", null);
        
        String defaultCity = service.getCityOrDefault(personNoAddress, "Unknown");
        assertThat(defaultCity).isEqualTo("Unknown");
    }
}
