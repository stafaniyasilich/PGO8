public class Main {
    public static void main(String[] args) {
        // Ex 1
        UserValidator validator = new UserValidator();
        validator.addRule(form -> form.email().contains("@"));
        validator.addRule(form -> form.password().length() >= 8);
        validator.addRule(form -> form.age() >= 18);
        UserForm form1 = new UserForm("anna@example.com", "secure123", 20);
        System.out.println(validator.isValid(form1));

        // Ex 2
        PriceCalculator calculator = new PriceCalculator();
        ServiceOrder order2 = new ServiceOrder("John Doe", 10.0, 50.0);
        PriceStrategy standard = o -> o.hours() * o.hourRate();
        PriceStrategy discount = o -> (o.hours() * o.hourRate()) * 0.9;
        PriceStrategy weekend = o -> (o.hours() * o.hourRate()) * 1.25;
        System.out.println(calculator.calculate(order2, standard));

        // Ex 3
        Order order3 = new Order("ORD-100", "Anna Kowalska");
        order3.addItem(new Order.OrderItem("Keyboard", 249.99, 1));
        order3.addItem(new Order.OrderItem("Mouse", 99.99, 2));
        OrderSummary summary = new OrderSummary(order3.getOrderNumber(), order3.getCustomerName(), order3.total());
        System.out.println(summary);

        // Ex 4
        LibraryAccount account = new LibraryAccount("John Smith", 3, 5);
        LibraryAccount.FineCalculator fineCalculator = account.new FineCalculator();
        double fine = fineCalculator.calculate();
        MessagePrinter printer = message -> System.out.println("[LIBRARY] " + message);
        printer.print("Reader: " + account.getReaderName() + ", fine: " + fine + " PLN");
    }
}