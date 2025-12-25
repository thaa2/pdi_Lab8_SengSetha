package Lab8;
// Single Responsibility Principle
// There are three responsibilities 
// 1. calculateGrade
// 2. saveToDatabase
// 3. sendResultEmail
// 4. student (name , marks , email)

import java.util.Random;
class Student {
    String name ;
    int marks ;
    String email;
    Student(String name , int marks , String email){
        this.name = name ;
        this.email=email;
        this.marks = marks;
    }
}
class GradeCalculator{
    void calculateGrade(Student student ){
        System.out.println("Student name (Makie_Makie): "+student.name);
        System.out.println("Student marks: "+student.marks);
        if (student.marks<=100&&student.marks>=90) {
            System.out.println("Student Grade: A");
        }
        else if(student.marks<90&&student.marks>=80){
            System.out.println("Student Grade: B");
        }
        else if(student.marks<80&&student.marks>=70){
            System.out.println("Student Grade: C");
        }
        else if(student.marks<70&&student.marks>=60){
            System.out.println("Student Grade: D");
        }
         else if(student.marks<60&&student.marks>=50){
            System.out.println("Student Grade: E");
        }
        else if (student.marks<50&&student.marks>0){
            System.out.println("Student Grade: F");
        }
        else if (student.marks>100||student.marks<0){
            System.out.println("Invalid Mark");
        }
        System.out.println("Student Personal email: "+student.email);
        System.out.println("------------------------------------------------------------");
    }
}
class StudentRepository{
    void saveToDatabase(Student student){
        System.out.println("Student name: "+student.name);
        System.out.println("Student marks: "+student.marks);
        System.out.println("Student Personal email: "+student.email);
        System.out.println("------------------------------------------------------------");
    }
}
class EmailService{
    void sendResultEmail(Student student){
        Random rand = new Random ();
        int num = rand.nextInt(1000);
        System.out.println("Student name: "+student.name);
        System.out.println("Student personal email: "+student.email);
        System.out.println("Student school Email: "+student.name+"_p2025"+num+"@gmail.com");
        System.out.println("=======================================================================");
    }
}

public class Ex1 {
    public static void main(String[] args) {
        Student student = new Student ("Seng_Setha" , 57 , "sengsetha2@gamil.com");
        //Student student = new Student ("Soeun_Sela" , -80 , "sela2@gmail.com");
        //Student student2 = new Student ("Mao_Monin", 900 , "Monin007@gmail.com");
        GradeCalculator grade = new GradeCalculator();
        StudentRepository  repo = new StudentRepository();
        EmailService  email = new EmailService();


        grade.calculateGrade(student);
        repo.saveToDatabase(student);
        email.sendResultEmail(student);

        student = new Student ("Soeun_Sela" , -80 , "sela2@gmail.com");
        grade.calculateGrade(student);
        repo.saveToDatabase(student);
        email.sendResultEmail(student);

        student = new Student ("Mao_Monin", 900 , "Monin007@gmail.com");
        grade.calculateGrade(student);
        repo.saveToDatabase(student);
        email.sendResultEmail(student);
      
    }
}