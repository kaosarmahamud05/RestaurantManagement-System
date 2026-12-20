public class Customer extends Person {

    public Customer(String name, String phone) {
        super(name, phone);
    }

    @Override
    public void showRole() {
        System.out.println("Role: Customer");
        System.out.println("Name: " + name);
    }
}
