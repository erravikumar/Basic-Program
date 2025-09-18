import java.util.Scanner;

class ReverseNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("welcome Reverse  number...");

        System.out.println("Enter your number :");
        int num = sc.nextInt();
        int reversenumber = reversenumber(num);
        System.out.println("Reverse is your number : " + reversenumber);


    }

    public static int reversenumber(int num){
        int newNum=0;
        while (num > 0){
            int digit = num % 10;
            newNum = newNum * 10 + digit;
            num /=10;
        }
   return newNum;
    }
}