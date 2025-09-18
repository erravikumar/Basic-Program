import java.util.Scanner;

class AgeCalculator {

     public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

         System.out.println("Enter your age : ");
         int age= sc.nextInt();
         if(age <= 13 ){
             System.out.println("your child ");
         } else if ( age >= 13 && age <= 20) {
             System.out.println("Your  below ");

         } else if ( age >= 20 && age < 60) {
             System.out.println("Your Adult ");
         } else {
             System.out.println( " your senior");

         }
     }
}
