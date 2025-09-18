import java.util.Scanner;

class LeafRightShift {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your firs  num : ");

        int num = sc.nextInt();
        //left to right
        int result = num << 1;

        System.out.println("result is  left to right : " + result);

        // right to left
        int result1 = num >> 1;

        System.out.println("result is right to left : " + result1);


    }
}
