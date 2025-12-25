package Lab8;

import java.time.LocalDateTime;

interface Notification {
    // send the notification 
    void send();
    //check if the recipient is valid 
    boolean validate() ; 
    //save and print notification history 
    void logNotification ();
}
class Email implements Notification {
    String recipient ;
    String message ;
    LocalDateTime timestamp;

    Email(String recipient , String message ){
        this.recipient =recipient ;
        this.message = message ;
        this.timestamp = LocalDateTime.now();
    }
    //check if email address is correct
    public boolean validate (){
        return recipient.contains("@");
    }
    
    // Send Email 
    public void send (){
        if(validate()){
            System.out.println("Email Send To: "+recipient);
            logNotification(); // save log
        }
        
    }
    public void logNotification (){
        System.out.println("Emial Logged At: "+timestamp);
    }
}
//SMS Notification 
class SMS implements Notification {

    // Phone number 
    String recipient ;
    //message contend 
    String message ;
    //time created 
    LocalDateTime timeStamp;

    SMS (String recipient , String message ){
        this.recipient = recipient ;
        this.message = message ;
        this.timeStamp = LocalDateTime.now();
    }
    //check phone number must be at least 10 digits
    public boolean validate (){
        return recipient.length()<=10;
    }
    //Send SMS 
    public void send (){
        if(validate()){ 
        System.out.println("SMS send to: "+recipient );
        logNotification();
        }

    }
    //Log SMS 
    public void logNotification (){
        System.out.println("SMS Logged At: "+timeStamp);
    }
}
class Push implements Notification {

    //Device ID
    String recipient ;
    //Message Content
    String message ;
    //Time Created
    LocalDateTime timeStamp ;
    
    Push (String recipient , String message ){
        this.recipient = recipient ;
        this.message = message;
        this.timeStamp = LocalDateTime.now();
    }

    // Device ID must not be empty
    public boolean validate(){
        return !recipient.isEmpty();
    }
    public void send (){
        if(validate()){
            System.out.println("Push Sent to: "+recipient);
            logNotification();
        }
    }
    public void logNotification (){
        System.out.println("Push Logged At: "+timeStamp);
    }
}
public class Ex7 {
    public static void main (String[]args){
        Notification email = new Email ("sengsetha2@gmail.com", "Hello Setha!");
        email.send();

        Notification sms = new SMS("02345688" , "Don't forget to eat");
        sms.send();

        Notification push = new Push ("Device 1" , "Hello Push");
        push.send();
    }
}