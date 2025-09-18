import java.util.Scanner;

class PositiveNegative {

     public static void main(String[] args) {

         Scanner sc = new Scanner(System.in);

         System.out.println("Enter your number : ");

         int num=sc.nextInt();
         if(num >0){
             System.out.println("Your num is positive : ");
         } else if (num == 0) {
             System.out.println("Your num is zero : ");
         }else{
             System.out.println("your num is negative");
         }
     }
}
