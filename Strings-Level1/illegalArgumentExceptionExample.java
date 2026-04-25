import java.util.Scanner;

public class illegalArgumentExceptionExample {

    static void generateException(String text) {
        int start = 5;
        int end = 2;

        if (start > end) {
            throw new IllegalArgumentException("Start index is greater than end index");
        }

        System.out.println(text.substring(start, end));
    }

    static void handleException(String text) {
        int start = 5;
        int end = 2;

        try {
            if (start > end) {
                throw new IllegalArgumentException("Invalid index positions");
            }

            System.out.println(text.substring(start, end));

        } catch (IllegalArgumentException e) {
            System.out.println("IllegalArgumentException handled");
        } catch (RuntimeException e) {
            System.out.println("RuntimeException handled");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.next();

        try {
            generateException(text);
        } catch (IllegalArgumentException e) {
            System.out.println("IllegalArgumentException generated");
        }

        handleException(text);

        sc.close();
    }
}