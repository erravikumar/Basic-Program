import java.util.Scanner;

public class ArrayUtility {

    public static int[] inputArray(){
        Scanner sc =new Scanner(System.in);
        System.out.println("Please enter the number of elements : ");

        int size= sc.nextInt();

        int[] num=new int[size];

        for(int i=0; i<size ; i++){
//        int i =0;
//        while(i < size){
            System.out.println("Please enter the number of element no " + (i+1) + ":");

           num[i] = sc.nextInt();
//            i++;
        }
      return  num;
    }
}
