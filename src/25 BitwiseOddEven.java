import java.util.Scanner;
class BitwiseOddEven {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your firs  num : ");

        int num = sc.nextInt();

        if ((num & 1) == 1) {

            System.out.println("num is odd  ");

        }else {
            System.out.println("num is even  ");
        }
    }
}
