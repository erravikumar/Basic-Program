import java.util.Scanner;

class LoopPattern {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("we are here to print pattern...\n");

        System.out.println(" Please enter the  number of rows :");
        int num = sc.nextInt();
        printSecondPattern(num);
        //printFirstPatern(num);
        printSecondPattern(num);


    }

    public static void printSecondPattern(int maxRows) {

        int rows = maxRows;
        while (rows > 0) {

            int j = 0;
            while(j< rows-1){
                System.out.print("  ");
                j++;
            }

            int i = 0;
            while (i <= (maxRows-rows) ){
                System.out.print("* ");
                i++;
            }
            System.out.println();
            rows--;
        }
    }
}



//public static void printSecondPattern(int maxRows){
//
//        int rows=maxRows;
//        while(rows > 0){
//            System.out.print("*");
//            int i=1;
//            while (i < rows){
//                System.out.print(" *");
//                i++;
//            }
//            System.out.println();
//            rows--;
//        }
//    }
//}






//    public static void printFirstPatern( int maxRows){
//
//         int row=0;
//         while(row < maxRows){
//             System.out.print("*");
//             int i=0;
//             while (i < row){
//                 System.out.print(" *");
//                 i++;
//             }
//             System.out.println();
//             row++;
//         }
//     }


