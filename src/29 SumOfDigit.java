import java.util.Scanner;

class SumOfDigit {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to factorial number print...");

        System.out.print("Enter your  number: ");
        int num = sc.nextInt();
        int sum=sumDigit(num);

        System.out.print("sum os digit is :: " + sum);

    }

    public static int sumDigit(int num){

        int sum =0;
        while ((num > 0)) {

            sum +=num % 10;
            num /=10;
        }
        return sum;
    }
}
