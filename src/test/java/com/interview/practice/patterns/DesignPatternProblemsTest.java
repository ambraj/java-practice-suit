//package com.interview.practice.patterns;
//
//import org.junit.jupiter.api.DisplayName;
//import org.junit.jupiter.api.Test;
//
//import java.util.*;
//
//import static org.assertj.core.api.Assertions.assertThat;
//import static org.assertj.core.api.Assertions.assertThatThrownBy;
//
//
//@DisplayName("Design Patterns Test Suite")
//class DesignPatternProblemsTest {
//
//    @Test
//    @DisplayName("Test 1: Singleton pattern - thread safety")
//    void testSingleton() throws Exception {
//        // Use reflection to access getInstance
//        var method = DesignPatternProblems.DatabaseConnection.class.getMethod("getInstance");
//
//        Object instance1 = method.invoke(null);
//        Object instance2 = method.invoke(null);
//
//        assertThat(instance1).isSameAs(instance2);
//
//        // Test thread safety
//        Set<Object> instances = Collections.synchronizedSet(new HashSet<>());
//        List<Thread> threads = new ArrayList<>();
//
//        for (int i = 0; i < 10; i++) {
//            Thread thread = new Thread(() -> {
//                try {
//                    instances.add(method.invoke(null));
//                } catch (Exception e) {
//                    throw new RuntimeException(e);
//                }
//            });
//            threads.add(thread);
//            thread.start();
//        }
//
//        for (Thread thread : threads) {
//            thread.join();
//        }
//
//        assertThat(instances).hasSize(1);
//    }
//
//    @Test
//    @DisplayName("Test 2: Factory pattern - create notifications")
//    void testFactory() {
//        DesignPatternProblems.Notification email =
//                DesignPatternProblems.NotificationFactory.createNotification("EMAIL");
//        DesignPatternProblems.Notification sms =
//                DesignPatternProblems.NotificationFactory.createNotification("SMS");
//        DesignPatternProblems.Notification push =
//                DesignPatternProblems.NotificationFactory.createNotification("PUSH");
//
//        assertThat(email).isInstanceOf(DesignPatternProblems.EmailNotification.class);
//        assertThat(sms).isInstanceOf(DesignPatternProblems.SMSNotification.class);
//        assertThat(push).isInstanceOf(DesignPatternProblems.PushNotification.class);
//
//        assertThat(email.getType()).isEqualTo("EMAIL");
//        assertThat(sms.getType()).isEqualTo("SMS");
//        assertThat(push.getType()).isEqualTo("PUSH");
//    }
//
//    @Test
//    @DisplayName("Test 2: Factory pattern - invalid type")
//    void testFactory_InvalidType() {
//        assertThatThrownBy(() ->
//                DesignPatternProblems.NotificationFactory.createNotification("INVALID"))
//                .isInstanceOf(IllegalArgumentException.class);
//    }
//
//    @Test
//    @DisplayName("Test 3: Builder pattern - required fields")
//    void testBuilder_RequiredFields() {
//        DesignPatternProblems.User user = new DesignPatternProblems.User.Builder()
//                .username("john_doe")
//                .email("john@example.com")
//                .build();
//
//        assertThat(user.getUsername()).isEqualTo("john_doe");
//        assertThat(user.getEmail()).isEqualTo("john@example.com");
//        assertThat(user.getFirstName()).isNull();
//        assertThat(user.getAge()).isEqualTo(0);
//    }
//
//    @Test
//    @DisplayName("Test 3: Builder pattern - all fields")
//    void testBuilder_AllFields() {
//        DesignPatternProblems.User user = new DesignPatternProblems.User.Builder()
//                .username("jane_doe")
//                .email("jane@example.com")
//                .firstName("Jane")
//                .lastName("Doe")
//                .age(28)
//                .phone("123-456-7890")
//                .build();
//
//        assertThat(user.getUsername()).isEqualTo("jane_doe");
//        assertThat(user.getEmail()).isEqualTo("jane@example.com");
//        assertThat(user.getFirstName()).isEqualTo("Jane");
//        assertThat(user.getLastName()).isEqualTo("Doe");
//        assertThat(user.getAge()).isEqualTo(28);
//        assertThat(user.getPhone()).isEqualTo("123-456-7890");
//    }
//
//    @Test
//    @DisplayName("Test 4: Observer pattern - add and notify")
//    void testObserver() {
//        DesignPatternProblems.StockMarket market = new DesignPatternProblems.StockMarket();
//
//        TestObserver observer1 = new TestObserver("Observer1");
//        TestObserver observer2 = new TestObserver("Observer2");
//
//        market.addObserver(observer1);
//        market.addObserver(observer2);
//
//        market.setStockPrice("AAPL", 150.0);
//
//        assertThat(observer1.lastStock).isEqualTo("AAPL");
//        assertThat(observer1.lastPrice).isEqualTo(150.0);
//        assertThat(observer2.lastStock).isEqualTo("AAPL");
//        assertThat(observer2.lastPrice).isEqualTo(150.0);
//    }
//
//    @Test
//    @DisplayName("Test 4: Observer pattern - remove observer")
//    void testObserver_Remove() {
//        DesignPatternProblems.StockMarket market = new DesignPatternProblems.StockMarket();
//
//        TestObserver observer1 = new TestObserver("Observer1");
//        TestObserver observer2 = new TestObserver("Observer2");
//
//        market.addObserver(observer1);
//        market.addObserver(observer2);
//        market.removeObserver(observer1);
//
//        market.setStockPrice("GOOGL", 2800.0);
//
//        assertThat(observer1.lastStock).isNull(); // Not notified
//        assertThat(observer2.lastStock).isEqualTo("GOOGL");
//    }
//
//    @Test
//    @DisplayName("Test 5: Strategy pattern - payment processing")
//    void testStrategy() {
//        DesignPatternProblems.ShoppingCart cart = new DesignPatternProblems.ShoppingCart();
//
//        DesignPatternProblems.PaymentStrategy creditCard =
//                new DesignPatternProblems.CreditCardPayment("1234-5678-9012-3456");
//
//        cart.setPaymentStrategy(creditCard);
//        assertThat(cart.getActivePaymentType()).isEqualTo("CREDIT_CARD");
//        assertThat(cart.checkout(100.0)).isTrue();
//
//        DesignPatternProblems.PaymentStrategy paypal =
//                new DesignPatternProblems.PayPalPayment("user@example.com");
//
//        cart.setPaymentStrategy(paypal);
//        assertThat(cart.getActivePaymentType()).isEqualTo("PAYPAL");
//        assertThat(cart.checkout(50.0)).isTrue();
//    }
//
//    @Test
//    @DisplayName("Test 6: Decorator pattern - coffee with add-ons")
//    void testDecorator() {
//        DesignPatternProblems.Coffee coffee = new DesignPatternProblems.SimpleCoffee();
//        assertThat(coffee.getCost()).isEqualTo(2.0);
//        assertThat(coffee.getDescription()).isEqualTo("Simple Coffee");
//
//        // Add milk
//        coffee = new DesignPatternProblems.MilkDecorator(coffee);
//        assertThat(coffee.getCost()).isEqualTo(2.5); // 2.0 + 0.5
//        assertThat(coffee.getDescription()).contains("Milk");
//
//        // Add sugar
//        coffee = new DesignPatternProblems.SugarDecorator(coffee);
//        assertThat(coffee.getCost()).isEqualTo(2.75); // 2.5 + 0.25
//        assertThat(coffee.getDescription()).contains("Sugar");
//    }
//
//    @Test
//    @DisplayName("Test 6: Decorator pattern - multiple decorators")
//    void testDecorator_Multiple() {
//        DesignPatternProblems.Coffee coffee = new DesignPatternProblems.SimpleCoffee();
//        coffee = new DesignPatternProblems.MilkDecorator(coffee);
//        coffee = new DesignPatternProblems.MilkDecorator(coffee); // Double milk
//        coffee = new DesignPatternProblems.SugarDecorator(coffee);
//
//        assertThat(coffee.getCost()).isEqualTo(3.25); // 2.0 + 0.5 + 0.5 + 0.25
//    }
//
//    @Test
//    @DisplayName("Test 7: Adapter pattern - legacy printer")
//    void testAdapter() {
//        DesignPatternProblems.LegacyPrinter legacyPrinter =
//                new DesignPatternProblems.LegacyPrinter();
//
//        DesignPatternProblems.ModernPrinter adapter =
//                new DesignPatternProblems.PrinterAdapter(legacyPrinter);
//
//        // Should not throw exception
//        assertThatCode(() -> adapter.printDocument("Test document"))
//                .doesNotThrowAnyException();
//    }
//
//    @Test
//    @DisplayName("Test 8: Template Method pattern - CSV processor")
//    void testTemplateMethod() {
//        DesignPatternProblems.DataProcessor processor =
//                new DesignPatternProblems.CSVDataProcessor();
//
//        List<String> input = Arrays.asList("apple", null, "banana", "", "cherry");
//        List<String> result = processor.process(input);
//
//        // Should remove null/empty and convert to uppercase
//        assertThat(result)
//                .hasSize(3)
//                .containsExactly("APPLE", "BANANA", "CHERRY");
//    }
//
//    @Test
//    @DisplayName("Test 8: Template Method pattern - empty input")
//    void testTemplateMethod_EmptyInput() {
//        DesignPatternProblems.DataProcessor processor =
//                new DesignPatternProblems.CSVDataProcessor();
//
//        List<String> result = processor.process(Collections.emptyList());
//        assertThat(result).isEmpty();
//    }
//
//    // Helper class for observer testing
//    private static class TestObserver implements DesignPatternProblems.Observer {
//        private String name;
//        String lastStock;
//        Double lastPrice;
//
//        TestObserver(String name) {
//            this.name = name;
//        }
//
//        @Override
//        public void update(String stock, double price) {
//            this.lastStock = stock;
//            this.lastPrice = price;
//        }
//    }
//}
