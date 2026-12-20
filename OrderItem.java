public class OrderItem {
    private String foodName;
    private double unitPrice;
    private int quantity;

    public OrderItem(Food food, int quantity) {
        this.foodName = food.getName();
        this.unitPrice = food.getPrice();
        this.quantity = quantity;
    }

    public double getSubtotal() {
        return unitPrice * quantity;
    }

    public void display() {
        System.out.printf("%-20s %-10d %.2f%n",
                foodName, quantity, getSubtotal());
    }
}
