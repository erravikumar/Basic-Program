import java.util.Scanner;

class Swap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome Swap station \n\n");
        System.out.println("Enter Value of A : ");
        int a =sc.nextInt();
        System.out.println("Enter value of B : ");
        int b= sc.nextInt();
        int c= a;
        a = b;
        b=c;
        System.out.println("Swape to done....");
        System.out.println("Value of A : " + a);
        System.out.println("Value of B : " + b);
    }
}
