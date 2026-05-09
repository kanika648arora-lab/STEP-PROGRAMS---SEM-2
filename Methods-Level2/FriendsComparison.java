import java.util.Scanner;

class FriendsComparison {

    public static int findYoungest(int[] ages) {

        int youngest = 0;

        for (int i = 1; i < ages.length; i++) {

            if (ages[i] < ages[youngest]) {
                youngest = i;
            }
        }

        return youngest;
    }

    public static int findTallest(int[] heights) {

        int tallest = 0;

        for (int i = 1; i < heights.length; i++) {

            if (heights[i] > heights[tallest]) {
                tallest = i;
            }
        }

        return tallest;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] names = {"Amar", "Akbar", "Anthony"};

        int[] ages = new int[3];

        double[] heights = new double[3];

        for (int i = 0; i < 3; i++) {

            System.out.print("Enter age of " + names[i] + ": ");
            ages[i] = sc.nextInt();

            System.out.print("Enter height of " + names[i] + " in cm: ");
            heights[i] = sc.nextDouble();
        }

        int youngestIndex = findYoungest(ages);

        int tallestIndex = findTallest(
                new int[]{(int) heights[0], (int) heights[1], (int) heights[2]});

        System.out.println("Youngest Friend: " + names[youngestIndex]);

        System.out.println("Tallest Friend: " + names[tallestIndex]);

        sc.close();
    }
}