package Task3.b;

public class TestAccount {
    public static void main(String[] args){

        Customer c1 = new Customer(4455,"Crusty",'m');

        Account acc1 = new Account(515, c1, 20000);

        // Customer information
        System.out.println("Customer information");
        System.out.println("Customer ID: " + c1.getID());
        System.out.println("Customer name: " + acc1.getCustomerName());
        System.out.println("Customer info: " + acc1.getCustomer() + "\n");

        // Customer balance with deposit and new balance
        System.out.println("Balance and deposit");
        System.out.println("Balance: " + acc1.getBalance());
        acc1.deposit(3500);
        System.out.println("New balance: " + acc1.getBalance() + "\n");

        // Customer balance with withdrawal and new balance
        System.out.println("Balance and withdrawal");
        System.out.println("Balance: " + acc1.getBalance());
        acc1.withdraw(7688.00);
        System.out.println("New balance: " + acc1.getBalance() + "\n");

        // Customer toString
        System.out.println("Customer toString");
        System.out.println(acc1);
    }



}
