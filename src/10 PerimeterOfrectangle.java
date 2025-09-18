import java.util.Scanner;

class PerimeterOfrectangle {

     public static void main(String[] args) {

         Scanner sc = new Scanner(System.in);

         System.out.println("perimeter rectangle ....");

         System.out.println("Enter perimeter of A cm : ");
         int a =sc.nextInt();

         System.out.println("Enter perimeter of B cm : ");
         int b =sc.nextInt();

         System.out.println("Enter perimeter of  C cm : ");
         int c =sc.nextInt();

         System.out.println("Enter perimeter of D cm : ");
         int d =sc.nextInt();

         int rectangle=a+b+c+d;

         System.out.println("perimeter of rectangle ABCD : " + rectangle +"cm");
     }
}
