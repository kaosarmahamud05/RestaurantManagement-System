import java.util.ArrayList;

public class Restaurant {
    private ArrayList<Food> foods;
    private ArrayList<Order> orders;

    private int nextFoodId = 6;
    private int nextOrderId = 1;

    public Restaurant() {
        foods = new ArrayList<>();
        orders = new ArrayList<>();

        foods.add(new Food(1, "Burger", 250));
        foods.add(new Food(2, "Pizza", 550));
        foods.add(new Food(3, "Pasta", 300));
        foods.add(new Food(4, "Chicken Fry", 180));
        foods.add(new Food(5, "Coffee", 120));
    }

    public void viewFoods() {
        System.out.println("\n--------- FOOD MENU ---------");
        System.out.printf("%-5s %-20s %s%n", "ID", "Food Name", "Price");

        for (Food food : foods) {
            food.display();
        }
    }

    public void addFood(String name, double price) {
        foods.add(new Food(nextFoodId++, name, price));
        System.out.println("Food added successfully!");
    }

    public void updateFood(int id, String name, double price) {
        for (Food food : foods) {
            if (food.getId() == id) {
                food.setName(name);
                food.setPrice(price);
                System.out.println("Food updated!");
                return;
            }
        }

        System.out.println("Food not found!");
    }

    public void deleteFood(int id) {
        for (Food food : foods) {
            if (food.getId() == id) {
                foods.remove(food);
                System.out.println("Food deleted!");
                return;
            }
        }

        System.out.println("Food not found!");
    }

    public Food findFood(int id) {
        for (Food food : foods) {
            if (food.getId() == id) {
                return food;
            }
        }

        return null;
    }

    public void placeOrder(Order order) {
        orders.add(order);
        order.printBill();
    }

    public int generateOrderId() {
        return nextOrderId++;
    }

    public void orderHistory() {
        if (orders.isEmpty()) {
            System.out.println("No orders available!");
            return;
        }

        for (Order order : orders) {
            order.printBill();
        }
    }

    public void salesReport() {
        double totalSales = 0;

        for (Order order : orders) {
            totalSales += order.getTotal();
        }

        System.out.println("\n======= SALES REPORT =======");
        System.out.println("Total Orders: " + orders.size());
        System.out.printf("Total Sales: %.2f BDT%n", totalSales);
        System.out.println("============================");
    }
}
