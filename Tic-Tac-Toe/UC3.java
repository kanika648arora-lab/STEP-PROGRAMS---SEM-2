import java.util.Scanner;

public class UC3 {

    static int getUserInput(Scanner sc) {
        System.out.print("Enter slot number (1-9): ");
        return sc.nextInt();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int slot = getUserInput(sc);

        System.out.println("Entered Slot: " + slot);

        sc.close();
    }
}