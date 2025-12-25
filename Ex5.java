package Lab8;
interface Payment {
    void pay();
    void refund();
    String getStatus();
}
 class PaytmPayment implements Payment {
    String transectionID ;
    double amount ;
    PaytmPayment (String transectionID , double amount){
        this.transectionID = transectionID ;
        this.amount = amount ;
    }
    @Override
    public void pay(){
        System.out.println("Transection ID: "+transectionID);
        System.out.println("The amount of payment: "+amount+" USD");
        System.out.println("Paytm Payment successful!");
    }
    @Override
    public void refund(){
        System.out.println("Transection ID: "+transectionID);
        System.out.println("The amount of refund: "+amount+" USD");
        System.out.println("Paytm Refund Successful!");
    }
    @Override
    public String getStatus() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getStatus'");
    }


}
class CreditCardPayment implements Payment {
    String transectionID ;
    double amount ;
    CreditCardPayment(String transectionID , double amount){
        this.transectionID =  transectionID ;
        this.amount = amount ;
    }
    @Override
    public void pay() {
        System.out.println("Transection ID: "+transectionID);
        System.out.println("The amount of payment: "+amount+" USD");
        System.out.println("Credit Card Payment Successful!");
    }

    @Override
    public void refund() {
        System.out.println("Credit Card Refund Successful!");
    }

    @Override
    public String getStatus() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getStatus'");
    }
    
}
class ShoppingCart {
    //constructor injection
    private Payment payment ;
    ShoppingCart (Payment payment){
        this.payment = payment ;
    }

    public void makePayment(){
        payment.pay();
    }
    public void makeRefund(){
        payment.refund();
    }
}
public class Ex5 {
    public static void main(String[] args) {
        Payment payment;
        payment = new CreditCardPayment("p12345678765" , 789);

        ShoppingCart cart;
        cart = new ShoppingCart(payment);
        cart.makePayment();

        payment = new PaytmPayment("12345678", 300);
        cart = new ShoppingCart(payment);
        cart.makePayment();
        cart.makeRefund();


    }
}
