package Lab8;
class OrderService {
    String orderId;
    String customerName ;
    String orderItem ;

    OrderService(String orderId , String customerName , String orderItem ){
        this.orderId = orderId ;
        this.customerName = customerName ;
        this.orderItem = orderItem ; 
    }
    void takeOrder (){
        System.out.println("The Order Id: "+orderId);
        System.out.println("Customer Name: "+customerName);
        System.out.println("The Item Name: "+orderItem);
    }
}

class BillingService {
    double subTotal ;
    double tax ;
    double totalAmount ;

    BillingService (double subTotal , double tax ){
        this.subTotal = subTotal ;
        this.tax = tax ;
    }
    void calculateBill (){
        totalAmount = tax + subTotal ;
        System.out.println("The Subtotal: "+subTotal+" USD");
        System.out.println("The Tax: "+tax+" USD");
        System.out.println("The Total Amount: "+totalAmount+" USD");
    }
}
class OrderRepository {
    String databaseConnection ;
    int orderTable ;
    boolean isSaved = true;

    OrderRepository ( int orderTable , boolean isSaved){
        this.orderTable = orderTable ;
        this.isSaved = isSaved;
    }
    void saveOrder (){
        System.out.println("Save to the database!");
        System.out.println("Table Ordered: "+orderTable);
        System.out.println("Information Saved!");
    }
}
class InvoiceEmailService {
    String recipientEmail ;
    String emailSubject ;
    String emailBody ;

    InvoiceEmailService (String recipientEmail , String emailSubject , String emailBody ){
        this.recipientEmail = recipientEmail ;
        this.emailSubject = emailSubject ;
        this.emailBody = emailBody ; 
    }

    void sendInvoice (BillingService billservice){
        System.out.println("Customer Email: "+recipientEmail);
        System.out.println(emailSubject);
        System.out.println(emailBody);
        System.out.println("Total: "+billservice.totalAmount+" USD");
    }
}
public class Ex6 {
    public static void main(String[] args) {
    OrderService orderservice = new OrderService("p23456789", "Seng Setha", "Table");
    BillingService billservice = new BillingService(120, 10);
    OrderRepository orderrepository = new OrderRepository(5, true) ;
    InvoiceEmailService invoice = new InvoiceEmailService("sengsetha2@gamil.com","Order Invoice" , "Thank for your order!");

    orderservice.takeOrder();
    billservice.calculateBill();
    orderrepository.saveOrder();
    invoice.sendInvoice(billservice);
    }
}
