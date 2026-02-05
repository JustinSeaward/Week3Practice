package Task3.a;

public class TestCustomer {
    public static void main(String[] args) {
          Customer c1 = new Customer(4818,"Rusty",30);
            System.out.println("ID: " + c1.getID());
            System.out.println("Name: " + c1.getName());
            c1.setDiscount(50);
            System.out.println("Discount: " + c1.getDiscount() + "%");
            System.out.println(c1);
    }
}
