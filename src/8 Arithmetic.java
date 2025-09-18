import java.util.Scanner;

class Arithmetic {

     public static void main(String[] args) {
         Scanner sc= new Scanner(System.in);
         System.out.println("Welcome Shows results : ");

         System.out.println("Enter your first no : ");
        int a= sc.nextInt();
         System.out.println("Enter your Second no : ");
         int b= sc.nextInt();

         int c= a+b;
         int d= a*b;
         int e= a-b;
         int f= a/b;
         int g= a%b;

         System.out.println(" Two no add : " + c);
         System.out.println(" Two no mul : " + d);
         System.out.println(" Two no sub : " + e);
         System.out.println(" Two no div : " + f);
         System.out.println(" Two no mod : " + g);
     }
}

