class FootballTeamHeight {

    public static int[] generateHeights() {

        int[] heights = new int[11];

        for (int i = 0; i < 11; i++) {
            heights[i] = (int)(Math.random() * 101) + 150;
        }

        return heights;
    }

    public static int findSum(int[] heights) {

        int sum = 0;

        for (int i = 0; i < heights.length; i++) {
            sum = sum + heights[i];
        }

        return sum;
    }

    public static double findMean(int[] heights) {

        int sum = findSum(heights);

        return (double)sum / heights.length;
    }

    public static int findShortest(int[] heights) {

        int shortest = heights[0];

        for (int i = 1; i < heights.length; i++) {

            if (heights[i] < shortest) {
                shortest = heights[i];
            }
        }

        return shortest;
    }

    public static int findTallest(int[] heights) {

        int tallest = heights[0];

        for (int i = 1; i < heights.length; i++) {

            if (heights[i] > tallest) {
                tallest = heights[i];
            }
        }

        return tallest;
    }

    public static void main(String[] args) {

        int[] heights = generateHeights();

        System.out.println("Football Player Heights:");

        for (int i = 0; i < heights.length; i++) {
            System.out.println(heights[i] + " cm");
        }

        System.out.println("Shortest Height: " + findShortest(heights));

        System.out.println("Tallest Height: " + findTallest(heights));

        System.out.println("Mean Height: " + findMean(heights));
    }
}