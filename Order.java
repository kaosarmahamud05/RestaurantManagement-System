import java.util.ArrayList;

public class Order {
    private int orderId;
    private Customer customer;
    private ArrayList<OrderItem> items;

    public Order(int orderId, Customer customer) {
        this.orderId = orderId;
        this.customer = customer;
        items = new ArrayList<>();
    }

    public void addItem(OrderItem item) {
        items.add(item);
    }

    public double getSubtotal() {
        double total = 0;

        for (OrderItem item : items) {
            total += item.getSubtotal();
        }

        return total;
    }

    public double getTotal() {
        double subtotal = getSubtotal();
        double vat = subtotal * 0.05;
        return subtotal + vat;
    }

    public void printBill() {
        System.out.println("\n========== CUSTOMER BILL ==========");
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer: " + customer.getName());
        System.out.println("-----------------------------------");

        System.out.printf("%-20s %-10s %s%n",
                "Food", "Quantity", "Price");

        for (OrderItem item : items) {
            item.display();
        }

        double subtotal = getSubtotal();
        double vat = subtotal * 0.05;

        System.out.println("-----------------------------------");
        System.out.printf("Subtotal: %.2f%n", subtotal);
        System.out.printf("VAT (5%%): %.2f%n", vat);
        System.out.printf("Total: %.2f%n", getTotal());
        System.out.println("===================================");
    }
}
