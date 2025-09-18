import java.util.Scanner;
class Grading {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your num : ");
        int num= sc.nextInt();
        if(num >= 90 ){
            System.out.println("your grade is A ");
        } else if ( num >= 75) {
            System.out.println("Your grade is B");

        } else if ( num >= 60) {
            System.out.println("Your grade is c ");
        } else if ( num >= 30) {
            System.out.println("Your grade is D ");
        }else {
            System.out.println("Your grade is F ");

    }
    }
}
