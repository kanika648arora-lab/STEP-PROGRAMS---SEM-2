import java.util.Scanner;

public class CharacterFrequencyUnique {

    // Method to find unique characters using nested loops
    public static char[] getUniqueCharacters(String text) {
        char[] temp = new char[text.length()];
        int count = 0;

        for (int i = 0; i < text.length(); i++) {
            char current = text.charAt(i);
            boolean exists = false;
            for (int j = 0; j < count; j++) {
                if (temp[j] == current) {
                    exists = true;
                    break;
                }
            }
            if (!exists) {
                temp[count++] = current;
            }
        }

        char[] unique = new char[count];
        for (int i = 0; i < count; i++) {
            unique[i] = temp[i];
        }
        return unique;
    }

    // Method to map unique characters to their frequencies in a 2D String array
    public static String[][] getFrequenciesWithUnique(String text) {
        int[] asciiFreq = new int[256];
        for (int i = 0; i < text.length(); i++) {
            asciiFreq[text.charAt(i)]++;
        }

        char[] uniqueChars = getUniqueCharacters(text);
        String[][] result = new String[uniqueChars.length][2];

        for (int i = 0; i < uniqueChars.length; i++) {
            result[i][0] = String.valueOf(uniqueChars[i]);
            result[i][1] = String.valueOf(asciiFreq[uniqueChars[i]]);
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = scanner.nextLine();

        String[][] frequencies = getFrequenciesWithUnique(text);

        System.out.println("Character\tFrequency");
        for (String[] pair : frequencies) {
            System.out.println("'" + pair[0] + "'\t\t" + pair[1]);
        }

        scanner.close();
    }
}