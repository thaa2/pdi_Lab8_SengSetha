package Lab8;
// For calling feature 
interface Callable {
    void call();
}
// For messaging feature
interface Messageable{
    void message ();
}
// For internet feature
interface Internetable {
    void browseInternet();
}
// For camera feature
interface Cameraable{
    void takePhoto();
}
//Basic Phone
class BasicPhone implements Callable , Messageable {
    String brand ;
    String model ;
    int batteryLevel;

    BasicPhone(String brand , String model , int batteryLevel){
        this.brand =brand ;
        this.model = model ;
        this.batteryLevel = batteryLevel ;
    }
    @Override
    public void message() {
        System.out.println("Sending an SMS... ");
    }

    @Override
    public void call() {
        System.out.println("Making a phone call...");
    }
    public void BasicphoneInfo(){
        System.out.println("Brand: "+brand);
        System.out.println("Model: "+model);
        System.out.println("Battery Level: "+batteryLevel+"%");
    }
}
class SmartPhone implements Callable , Messageable , Internetable , Cameraable {
    String brand ;
    String model ;
    int batteryLevel ;
    SmartPhone (String brand , String model , int batteryLevel){
        this.brand = brand ;
        this.model = model ;
        this.batteryLevel = batteryLevel;
    }
    @Override
    public void takePhoto() {
        System.out.println("Taking a photo...");
    }

    @Override
    public void browseInternet() {
        System.out.println("Browsing the internet...");
    }

    @Override
    public void message() {
        System.out.println("Sending a message...");
    }
    @Override
    public void call() {  
       System.out.println("Making a phone call..."); 
    }
    public void smartphoneInfo(){
        System.out.println("Brand: "+brand);
        System.out.println("Model: "+model);
        System.out.println("Battery Level: "+batteryLevel+"%");
    }
}
public class Ex4 {
    public static void main (String[]args){
        SmartPhone smartphone ; // create an object for smart phone 
        smartphone = new SmartPhone("Apple", "Iphone 17 pro max", 100);
        
        smartphone.smartphoneInfo();
        smartphone.message();
        smartphone.browseInternet();
        smartphone.call();
        smartphone.takePhoto();
        //basic phone 
        BasicPhone basicphone ;
        basicphone = new BasicPhone("Nokia", "1280", 100);
        basicphone.BasicphoneInfo();
        basicphone.message();
        basicphone.call();
    }

    
}
