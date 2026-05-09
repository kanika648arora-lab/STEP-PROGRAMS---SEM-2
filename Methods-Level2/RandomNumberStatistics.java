class RandomNumberStatistics {

    public static int[] generate4DigitRandomArray(int size) {

        int[] numbers = new int[size];

        for (int i = 0; i < size; i++) {

            numbers[i] = (int) (Math.random() * 9000) + 1000;
        }

        return numbers;
    }

    public static double[] findAverageMinMax(int[] numbers) {

        int sum = 0;

        int minimum = numbers[0];

        int maximum = numbers[0];

        for (int i = 0; i < numbers.length; i++) {

            sum = sum + numbers[i];

            minimum = Math.min(minimum, numbers[i]);

            maximum = Math.max(maximum, numbers[i]);
        }

        double average = (double) sum / numbers.length;

        return new double[]{average, minimum, maximum};
    }

    public static void main(String[] args) {

        int size = 5;

        int[] numbers = generate4DigitRandomArray(size);

        System.out.println("Generated Random Numbers:");

        for (int i = 0; i < numbers.length; i++) {

            System.out.println(numbers[i]);
        }

        double[] result = findAverageMinMax(numbers);

        System.out.println("\nAverage: " + result[0]);

        System.out.println("Minimum: " + result[1]);

        System.out.println("Maximum: " + result[2]);
    }
}