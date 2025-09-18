import java.util.Scanner;

class CompoundInterest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Compound interest ....");

        System.out.print("Enter your Principle amount : ");
        double p = sc.nextDouble();

        System.out.print("Enter your time (in years): ");
        double t = sc.nextDouble();

        System.out.print("Enter your interest rate : ");
        double r = sc.nextDouble();

        // Formula: A = P * (1 + r/100)^t
        double amount = p * Math.pow((1 + r / 100), t);

        double compoundInterest = amount - p;

        System.out.println("Total Compound Interest : " + compoundInterest);
        System.out.println("Final Amount : " + amount);
    }
}
