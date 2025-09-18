import java.util.Scanner;

class ArraySumAverage {
    public static void main(String[] args) {
        System.out.println("Welcome to Array sum and  Array Average..");

        int[] numArray = ArrayUtility.inputArray();

        long sum = sum(numArray);

        double avg =average(numArray);

        System.out.println("Sum of the number is : " + sum);
        System.out.println("Average of the number is : " + avg);

    }
    public  static  long sum(int[] numArray){

        long sum =0;
        for(int i=0; i < numArray.length; i++){
            sum += numArray[i];
        }
//        int i=0;
//        while (i < numArray.length){
//            sum += numArray[i];
//            i++;
//        }

        return sum;
    }

    public  static double average(int[] numArray){

        double sum =sum(numArray);

        return  (sum / numArray.length);
    }
}
