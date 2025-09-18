import java.util.Scanner;

class OddNum {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to odd number print...");

        System.out.print("Enter your number: ");
        int num = sc.nextInt();
        int sum = OddAllNum(num);
        System.out.println("odd sum till " + num + " is:" + sum);

    }

    public static int OddAllNum(int num) {
        int sum = 0;
        int i = 1;

            while (i <= num) {

                sum += i;
                i += 2;
            }
            return sum;
        }

    }

