import java.util.Scanner;

class AreaOfTriangle {

     public static void main(String[] args) {

         Scanner sc = new Scanner(System.in);

         System.out.println("Area of triangle ...");

         System.out.println("Enter triangle B : ");

         int B=sc.nextInt();

         System.out.println("Enter triangle H : ");
         int H = sc.nextInt();

         int area = (B * H) / 2;


         System.out.println("Area of triangle :  " + area);
     }
}
