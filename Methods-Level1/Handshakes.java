import java.util.Scanner;

class Handshakes {

    public static int calculateHandshakes(int numberOfStudents) {

        int handshakes = (numberOfStudents * (numberOfStudents - 1)) / 2;

        return handshakes;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numberOfStudents = sc.nextInt();

        int totalHandshakes = calculateHandshakes(numberOfStudents);

        System.out.println("Maximum number of handshakes: " + totalHandshakes);

        sc.close();
    }
}