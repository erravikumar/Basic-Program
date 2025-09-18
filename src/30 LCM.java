import java.util.Scanner;

class LCM {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("welcome lcm...");

        System.out.println("Enter your number :");
        int first= sc.nextInt();
        System.out.println("Enter your number :");
        int second= sc.nextInt();

        int lcm=lcm(first,second);
        System.out.println("Lcm of the two number : " + lcm);

    }

    public static  int lcm(int first , int second){

        int i=1;

        while (true){
            int factor= first * i;

            if(factor % second == 0){
                return factor;
            }
            i++;
        }
    }
}
