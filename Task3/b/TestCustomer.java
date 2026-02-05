package Task3.b;

public class TestCustomer {
    public static void main(String[] args){
        Customer cust1 = new Customer(4919,"Musty",'m');
        Customer cust2 = new Customer(4212,"Dusty",'f');

        // Customer 1
        System.out.println("Customer ID: " + cust1.getID());
        System.out.println("Customer name: " + cust1.getName());
        System.out.println("Customer gender: " + cust1.getGender());
        System.out.println(cust1 + "\n");

        //Customer 2
        System.out.println("Customer ID: " + cust2.getID());
        System.out.println("Customer name: " + cust2.getName());
        System.out.println("Customer gender: " + cust2.getGender());
        System.out.println(cust2);

    }
}
