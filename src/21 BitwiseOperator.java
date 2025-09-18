import java.util.Scanner;

class BitwiseOperator {

     public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

         System.out.println("Enter your firs  num : ");

         int num = sc.nextInt();

         System.out.println("Enter your second num : ");

         int num1 = sc.nextInt();

          int result=num & num1;
         System.out.println( " Result is and"+result);

         //bitwise or oprateros
         int result1=num | num1;
         System.out.println( " Result is or "+result1);
     }
}
