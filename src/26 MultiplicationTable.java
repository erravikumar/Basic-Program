import java.util.Scanner;

class MultiplicationTable {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to table ....\n");

        System.out.println("Enter your table of number : ");
        int num =sc.nextInt();

        multiplicationOfTable(num);




    }

    public static void multiplicationOfTable(int num){

        int i=1;
        while(i<=10){
            System.out.println(num + "X" + i + "=" + (num * i));
            i++;
        }
    }


}
