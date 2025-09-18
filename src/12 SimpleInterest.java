import java.util.Scanner;

class SimpleInterest {

     public static void main(String[] args) {

         Scanner sc = new Scanner(System.in);

         System.out.println("Simple interest ....");


         System.out.println("Enter your Principle amount : ");
         int p= sc.nextInt();

         System.out.println("Enter your time : ");
         int t= sc.nextInt();

         System.out.println("Enter your interest rate : ");
         int r= sc.nextInt();

         int interest= (p*t*r)/100;

         System.out.println("total simple interest calculate : " + interest);

     }
}
