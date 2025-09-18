import java.util.Scanner;

class BitwiseXor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your firs  num : ");

        int num = sc.nextInt();

        System.out.println("Enter your second num : ");

        int num1 = sc.nextInt();

        int result=num ^ num1;
        System.out.println( " Result is xor : "+result);

    }
}
