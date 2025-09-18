import java.util.Scanner;

class Factorial {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to factorial number print...");

        System.out.print("Enter your  number: ");
        int num = sc.nextInt();
        long fact=printFactorial(num);
        System.out.println("factorial is : " + fact);

    }
     public static  long printFactorial(int num){

     if(num <=2){
         return 1;
     }
     long fact=1;
     int i=2;
     while(i <= num){
         fact *=i;
         i++;
     }

        return fact;

     }

}
