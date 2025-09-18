import java.util.Scanner;

class BitwiseCompliment {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your firs  num : ");

        int num = sc.nextInt();

        int result = ~num;

        System.out.println("result is : " + result);

    }
}