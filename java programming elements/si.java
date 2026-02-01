import java.util.Scanner;

class SimpleInterestCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter principal: ");
        double principal = input.nextDouble();

        System.out.print("Enter rate of interest: ");
        double rate = input.nextDouble();

        System.out.print("Enter time: ");
        double time = input.nextDouble();

        double simpleInterest = (principal * rate * time) / 100.0;

        System.out.println("The Simple Interest is " + simpleInterest + " for Principal " + 
                           principal + ", Rate of Interest " + rate + " and Time " + time);
        input.close();
    }
}