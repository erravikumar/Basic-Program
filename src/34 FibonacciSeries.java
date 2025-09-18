import java.util.Scanner;

class FibonacciSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("welcome to fibonacci Series  number...");
        System.out.println("Enter your number :");
        int num = sc.nextInt();
        System.out.println("Here is the Fibonacii Series ...");
        printFibonacci(num);
    }
    public static void printFibonacci(int num){
        if(num <0) return;
        System.out.print("0 ");
        if(num == 0) return;
        System.out.print("1 ");

        int first=0,  second =1;
        while (first + second <= num){
            int third =first + second;

            System.out.print(third + " ");
            first = second;
            second =third;

        }

    }
}
