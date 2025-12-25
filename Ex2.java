// Open/close Principle 
package Lab8;
interface DiscountService{
    double Discount();
}
class StudentDiscount implements DiscountService{
    public double Discount(){
        return 10 ;
    }
}
class FestivalDiscount implements DiscountService{
    public double Discount(){
        return 20 ;
    }
}
class LoyalDiscount implements DiscountService{
    public double Discount (){
        return 15;
    }
}
class DiscountCalculator {
    public double calculate (DiscountService discount){
        return discount.Discount();
    }
}
public class Ex2 {
    public static void main (String[]args){
        DiscountCalculator calculator = new DiscountCalculator();
        StudentDiscount student = new StudentDiscount();
        FestivalDiscount festival = new FestivalDiscount();
        LoyalDiscount loyal = new LoyalDiscount();

        System.out.println("Student Discount: "+calculator.calculate(student)+"%");
        System.out.println("Festival Discount: "+calculator.calculate(festival)+"%");
        System.out.println("Loyal Discount: "+calculator.calculate(loyal)+"%");
    }
    
}
