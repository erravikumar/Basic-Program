import java.util.Scanner;

class GreatestOfThree {
     public static void main(String[] args) {
         Scanner sc= new Scanner(System.in);

         System.out.println("Enter your first num : ");

         int num1=sc.nextInt();
         System.out.println("Enter your second num : ");
         int num2= sc.nextInt();

         System.out.println("enter your third num : ");
         int num3= sc.nextInt();

         if(num1 >= num2 && num1 >= num3){
             System.out.println(num1+"is the gretest num1 :");
         } else if (num2>=num3) {
             System.out.println(num2 + " is the gretest num2 :");
         }else {
             System.out.println( num3 + " is the gretest num3 :");
         }
     }
}
