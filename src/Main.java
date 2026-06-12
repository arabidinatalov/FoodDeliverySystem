public class Main {
    public static void main(String[] args) {
        Customer customer = new Customer(1, "John Doe", "123456");

        Order order = new Order(1, customer);

        Pizza pizza = new Pizza(1, "Pepperoni", 15.0, "LARGE");
        Burger burger = new Burger(2, "Cheese Burger", 10.0, true);

        order.addItem(pizza);
        order.addItem(burger);

        order.printOrder();

        System.out.println("Total: " + order.calculateTotal());
        System.out.println("With Discount: " + order.calculateTotalWithDiscount());


    }
}