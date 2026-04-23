import java.util.Scanner;

public class CharacterFrequencyNestedLoops {

    // Method to compute frequencies using nested loops and return 1D String array
    public static String[] findFrequenciesNested(String text) {
        char[] chars = text.toCharArray();
        int[] freq = new int[chars.length];
        int validCount = 0;

        for (int i = 0; i < chars.length; i++) {
            if (chars[i] == '0') {
                continue;
            }
            freq[i] = 1;
            for (int j = i + 1; j < chars.length; j++) {
                if (chars[i] == chars[j]) {
                    freq[i]++;
                    chars[j] = '0'; // Mark duplicate as counted
                }
            }
            validCount++;
        }

        String[] result = new String[validCount];
        int index = 0;
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] != '0') {
                result[index++] = "'" + chars[i] + "' : " + freq[i];
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = scanner.nextLine();

        String[] frequencyEntries = findFrequenciesNested(text);

        System.out.println("Character Frequencies:");
        for (String entry : frequencyEntries) {
            System.out.println(entry);
        }

        scanner.close();
    }
}