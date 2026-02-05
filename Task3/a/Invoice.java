package Task3.a;

public class Invoice {
    private int ID;
    private Customer customer;
    private double amount;

    public Invoice(int ID, Customer customer,double amount){
        this.ID = ID;
        this.customer = customer;
        this.amount = amount;
    }

    public int getID() {
        return ID;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public String getAmount(){
        return String.format("%.2f",amount);
    }

    public void setAmount(double amount){
        this.amount = amount;
    }

    public String getCustomerName(){
        return customer.getName();
    }

    public double getAmountAfterDiscount(){
        return Math.round(amount*(1- (double)customer.getDiscount() /100.0)*100.0)/100.0;
    }

}
