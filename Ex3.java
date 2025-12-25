//Liskov Substitution Principle
package Lab8;
abstract class  Account {
    int accountNumber ;
    double balance ;
    String accountType ;

    Account (int accountNumber , double balance , String accountType){
        this.accountNumber = accountNumber ;
        this.balance = balance ;
        this.accountType = accountType ;
    }
    public void deposit(double amount){
        balance = balance + amount ;
    }
    public double getBalance (){
        return balance ;
    }
}
abstract class Withdrawableaccount extends Account {
     Withdrawableaccount(int accountNumber , double balance , String accountType){
        super(accountNumber, balance, accountType);
     }
     abstract void withdraw(double amount);
}
class SavingAccount extends Withdrawableaccount {

    SavingAccount (int accountNumber , double balance , String accountType){
        super(accountNumber, balance, "Saving Account");
    }
    @Override
    void withdraw(double amount) {
        if(amount<=balance){
            System.out.println("Balance: "+balance+" USD");
            balance = (double)balance - amount ;
            System.out.println("Account Number: "+accountNumber);
            System.out.println("Your Withdraw Amount: "+amount+" USD");
            System.out.println("Your Current Balance: "+balance+" USD");
        }
        else{
            System.out.print("Not Enough Money!");
        }
    }  
}
class Fixdepositaccount extends Account {
    Fixdepositaccount(int accountNumber , double balance , String accountType){
        super(accountNumber, balance, "Fix Deposit Account");
    }
    
}
public class Ex3 {
    public static void main (String[]args){
        Withdrawableaccount  sa = new SavingAccount(123456789 , 240 , "Saving Account") ;
       
        sa.withdraw(99.99);
    }
}
