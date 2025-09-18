import java.util.Scanner;

class FahrenheitOtCelsius {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Temperature converter.... : ");

        System.out.println("Enter your temp in F : ");
        float fah = sc.nextFloat();

        float cel= (fah - 32 ) *  5 / 9;

        System.out.println("your temp is : " + cel + "C");


    }
}