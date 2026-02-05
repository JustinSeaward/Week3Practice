package Task3.a;

public class TestInvoice {
    public static void main(String[] args) {
        Customer c1 = new Customer(4818,"Rusty",30);
        Customer c2 = new Customer(5409,"Not Rusty", 45);
        Invoice inv1 = new Invoice(2514,c1,278.65);
        System.out.println("Customer name: " + inv1.getCustomerName());
        System.out.println("Customer name and ID: " + inv1.getCustomer());
        System.out.println("Amount: " + inv1.getAmount());
        System.out.println("Amount after discount: " + inv1.getAmountAfterDiscount());
        inv1.setCustomer(c2); // Set new customer
        inv1.setAmount(500.0); // Set amount for the new customer
        System.out.println("Customer name: " + inv1.getCustomerName());
        System.out.println("Customer name and ID: " + inv1.getCustomer());
        System.out.println("Amount: " + inv1.getAmount());
        System.out.println("Amount after discount: " + inv1.getAmountAfterDiscount());
    }
}
