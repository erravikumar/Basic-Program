import java.util.Scanner;

class OddEven {
     public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         System.out.println("Enter your num : ");
         int num= sc.nextInt();

         if(num % 2 == 0){
             System.out.println("Number is even :");
         }else{
             System.out.println("num is odd");
         }
     }
}
