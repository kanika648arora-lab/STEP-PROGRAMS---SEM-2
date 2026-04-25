import java.util.Scanner;

public class convertStringToArray {

    static char[] convertToArray(String text) {
        char[] arr = new char[text.length()];

        for (int i = 0; i < text.length(); i++) {
            arr[i] = text.charAt(i);
        }

        return arr;
    }

    static boolean compareArrays(char[] a, char[] b) {
        if (a.length != b.length) {
            return false;
        }

        for (int i = 0; i < a.length; i++) {
            if (a[i] != b[i]) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.next();

        char[] userArray = convertToArray(text);
        char[] builtInArray = text.toCharArray();

        System.out.println("User-defined array:");
        for (char ch : userArray) {
            System.out.print(ch + " ");
        }

        System.out.println("\nBuilt-in array:");
        for (char ch : builtInArray) {
            System.out.print(ch + " ");
        }

        System.out.println("\nBoth arrays are same: " +
                compareArrays(userArray, builtInArray));

        sc.close();
    }
}