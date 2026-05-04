import java.util.Scanner;

class SpringSeason {

    public static boolean checkSpringSeason(int month, int day) {

        if (month == 3 && day >= 20 && day <= 31) {
            return true;
        }
        else if (month == 4 && day >= 1 && day <= 30) {
            return true;
        }
        else if (month == 5 && day >= 1 && day <= 31) {
            return true;
        }
        else if (month == 6 && day >= 1 && day <= 20) {
            return true;
        }
        else {
            return false;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter month: ");
        int month = sc.nextInt();

        System.out.print("Enter day: ");
        int day = sc.nextInt();

        boolean result = checkSpringSeason(month, day);

        if (result) {
            System.out.println("Its a Spring Season");
        }
        else {
            System.out.println("Not a Spring Season");
        }

        sc.close();
    }
}