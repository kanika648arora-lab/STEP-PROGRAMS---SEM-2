import java.util.Scanner;

class Flatten2DTo1DArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int rows = input.nextInt();

        System.out.print("Enter number of columns: ");
        int cols = input.nextInt();

        int[][] matrix = new int[rows][cols];
        int[] flattenedArray = new int[rows * cols];

        // Take inputs for 2D array
        System.out.println("Enter elements of matrix (" + rows + "x" + cols + "):");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = input.nextInt();
            }
        }

        // Copy 2D array elements to 1D array
        int index = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                flattenedArray[index] = matrix[i][j];
                index++;
            }
        }

        // Display 1D array
        System.out.print("1D Array elements: ");
        for (int i = 0; i < flattenedArray.length; i++) {
            System.out.print(flattenedArray[i] + " ");
        }
        System.out.println();

        input.close();
    }
}