import java.util.ArrayList;
import java.util.Scanner;

public class CustomerMain {
    private static final Scanner sc = new Scanner(System.in);

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter a number.");
            }
        }
    }

    private static void placeOrder(Restaurant restaurant) {
        System.out.print("Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Customer Phone: ");
        String phone = sc.nextLine();

        ArrayList<OrderItem> items = new ArrayList<>();

        while (true) {
            restaurant.viewFoods();
            int id = readInt("Enter Food ID (0 to finish): ");

            if (id == 0) {
                break;
            }

            Food food = restaurant.findFood(id);
            if (food == null) {
                System.out.println("Invalid Food ID!");
                continue;
            }

            int quantity = readInt("Enter Quantity: ");
            if (quantity <= 0) {
                System.out.println("Invalid quantity!");
                continue;
            }

            items.add(new OrderItem(food, quantity));
            System.out.println("Item added!");
        }

        if (items.isEmpty()) {
            System.out.println("No items ordered!");
            return;
        }

        Order order = new Order(restaurant.generateOrderId(), new Customer(name, phone));
        for (OrderItem item : items) {
            order.addItem(item);
        }

        restaurant.placeOrder(order);
    }

    public static void main(String[] args) {
        Restaurant restaurant = new Restaurant();

        while (true) {
            System.out.println("\n================================");
            System.out.println("       CUSTOMER ORDERING");
            System.out.println("================================");
            System.out.println("1. View Food Menu");
            System.out.println("2. Place Order");
            System.out.println("3. Exit");

            int choice = readInt("Enter Your Choice: ");

            switch (choice) {
                case 1:
                    restaurant.viewFoods();
                    break;
                case 2:
                    placeOrder(restaurant);
                    break;
                case 3:
                    System.out.println("Thank You!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
