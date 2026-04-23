import java.util.Scanner;

public class CharacterFrequencyAscii {

    // Method to find frequencies using ASCII array and return a 2D String array
    public static String[][] findCharacterFrequencies(String text) {
        int[] frequency = new int[256];

        for (int i = 0; i < text.length(); i++) {
            frequency[text.charAt(i)]++;
        }

        int uniqueCount = 0;
        for (int i = 0; i < 256; i++) {
            if (frequency[i] > 0) {
                uniqueCount++;
            }
        }

        String[][] result = new String[uniqueCount][2];
        boolean[] visited = new boolean[256];
        int index = 0;

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (!visited[ch]) {
                visited[ch] = true;
                result[index][0] = String.valueOf(ch);
                result[index][1] = String.valueOf(frequency[ch]);
                index++;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = scanner.nextLine();

        String[][] frequencies = findCharacterFrequencies(text);

        System.out.println("Character\tFrequency");
        for (String[] row : frequencies) {
            System.out.println("'" + row[0] + "'\t\t" + row[1]);
        }

        scanner.close();
    }
}