import java.util.ArrayList;
import java.util.Scanner;

public class RestaurantManagement {
    static Scanner sc = new Scanner(System.in);

    static int readInt(String message) {
        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter a number.");
            }
        }
    }

    static double readPrice(String message) {
        while (true) {
            System.out.print(message);

            try {
                double price = Double.parseDouble(sc.nextLine());

                if (Double.isFinite(price) && price > 0) {
                    return price;
                }

                System.out.println("Price must be positive!");
            } catch (NumberFormatException e) {
                System.out.println("Invalid price!");
            }
        }
    }

    static void placeCustomerOrder(Restaurant restaurant) {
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
            System.out.println("   RESTAURANT MANAGEMENT SYSTEM");
            System.out.println("================================");

            System.out.println("1. View Food Menu");
            System.out.println("2. Add New Food");
            System.out.println("3. Update Food");
            System.out.println("4. Delete Food");
            System.out.println("5. Record Customer Order");
            System.out.println("6. Order History");
            System.out.println("7. Sales Report");
            System.out.println("8. Exit");

            int choice = readInt("Enter Your Choice: ");

            switch (choice) {
                case 1:
                    restaurant.viewFoods();
                    break;
                case 2:
                    System.out.print("Food Name: ");
                    String name = sc.nextLine();

                    double price = readPrice("Food Price: ");

                    restaurant.addFood(name, price);
                    break;
                case 3:
                    int updateId = readInt("Enter Food ID: ");

                    System.out.print("New Food Name: ");
                    String newName = sc.nextLine();

                    double newPrice = readPrice("New Price: ");

                    restaurant.updateFood(updateId, newName, newPrice);
                    break;
                case 4:
                    int deleteId = readInt("Enter Food ID: ");

                    restaurant.deleteFood(deleteId);
                    break;
                case 5:
                    placeCustomerOrder(restaurant);
                    break;
                case 6:
                    restaurant.orderHistory();
                    break;
                case 7:
                    restaurant.salesReport();
                    break;
                case 8:
                    System.out.println("Thank You!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
