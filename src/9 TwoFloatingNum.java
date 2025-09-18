import java.util.Scanner;

class TwoFloatingNum {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to floating number : ");
        System.out.println("Enter first number : ");
        double a= sc.nextDouble();
        System.out.println("Enter second number");
        double b= sc.nextDouble();


        double c=a+b;

        System.out.println(" Two floating point number : " + c);

    }
}
