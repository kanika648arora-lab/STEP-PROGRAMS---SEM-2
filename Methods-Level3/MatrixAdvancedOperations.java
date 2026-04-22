class MatrixAdvancedOperations {

    public static double[][] generateMatrix(int rows, int columns) {

        double[][] matrix = new double[rows][columns];

        for (int i = 0; i < rows; i++) {

            for (int j = 0; j < columns; j++) {

                matrix[i][j] = (int)(Math.random() * 9) + 1;
            }
        }

        return matrix;
    }

    public static double[][] transpose(double[][] matrix) {

        int rows = matrix.length;

        int columns = matrix[0].length;

        double[][] result = new double[columns][rows];

        for (int i = 0; i < rows; i++) {

            for (int j = 0; j < columns; j++) {

                result[j][i] = matrix[i][j];
            }
        }

        return result;
    }

    public static double findDeterminant2x2(double[][] matrix) {

        return matrix[0][0] * matrix[1][1]
                - matrix[0][1] * matrix[1][0];
    }

    public static double findDeterminant3x3(double[][] matrix) {

        double determinant =
                matrix[0][0] * (matrix[1][1] * matrix[2][2]
                        - matrix[1][2] * matrix[2][1])

                - matrix[0][1] * (matrix[1][0] * matrix[2][2]
                        - matrix[1][2] * matrix[2][0])

                + matrix[0][2] * (matrix[1][0] * matrix[2][1]
                        - matrix[1][1] * matrix[2][0]);

        return determinant;
    }

    public static double[][] inverse2x2(double[][] matrix) {

        double determinant = findDeterminant2x2(matrix);

        if (determinant == 0) {
            return null;
        }

        double[][] inverse = new double[2][2];

        inverse[0][0] = matrix[1][1] / determinant;

        inverse[0][1] = -matrix[0][1] / determinant;

        inverse[1][0] = -matrix[1][0] / determinant;

        inverse[1][1] = matrix[0][0] / determinant;

        return inverse;
    }

    public static double[][] inverse3x3(double[][] matrix) {

        double determinant = findDeterminant3x3(matrix);

        if (determinant == 0) {
            return null;
        }

        double[][] inverse = new double[3][3];

        inverse[0][0] = (matrix[1][1] * matrix[2][2]
                - matrix[1][2] * matrix[2][1]) / determinant;

        inverse[0][1] = (matrix[0][2] * matrix[2][1]
                - matrix[0][1] * matrix[2][2]) / determinant;

        inverse[0][2] = (matrix[0][1] * matrix[1][2]
                - matrix[0][2] * matrix[1][1]) / determinant;

        inverse[1][0] = (matrix[1][2] * matrix[2][0]
                - matrix[1][0] * matrix[2][2]) / determinant;

        inverse[1][1] = (matrix[0][0] * matrix[2][2]
                - matrix[0][2] * matrix[2][0]) / determinant;

        inverse[1][2] = (matrix[0][2] * matrix[1][0]
                - matrix[0][0] * matrix[1][2]) / determinant;

        inverse[2][0] = (matrix[1][0] * matrix[2][1]
                - matrix[1][1] * matrix[2][0]) / determinant;

        inverse[2][1] = (matrix[0][1] * matrix[2][0]
                - matrix[0][0] * matrix[2][1]) / determinant;

        inverse[2][2] = (matrix[0][0] * matrix[1][1]
                - matrix[0][1] * matrix[1][0]) / determinant;

        return inverse;
    }

    public static void displayMatrix(double[][] matrix) {

        if (matrix == null) {

            System.out.println("Inverse does not exist.");

            return;
        }

        for (int i = 0; i < matrix.length; i++) {

            for (int j = 0; j < matrix[i].length; j++) {

                System.out.printf("%.2f\t", matrix[i][j]);
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        double[][] matrix2 = generateMatrix(2, 2);

        double[][] matrix3 = generateMatrix(3, 3);

        System.out.println("2 x 2 Matrix:");

        displayMatrix(matrix2);

        System.out.println("\nTranspose of 2 x 2 Matrix:");

        displayMatrix(transpose(matrix2));

        System.out.println("\nDeterminant of 2 x 2 Matrix:");

        System.out.println(findDeterminant2x2(matrix2));

        System.out.println("\nInverse of 2 x 2 Matrix:");

        displayMatrix(inverse2x2(matrix2));

        System.out.println("\n3 x 3 Matrix:");

        displayMatrix(matrix3);

        System.out.println("\nTranspose of 3 x 3 Matrix:");

        displayMatrix(transpose(matrix3));

        System.out.println("\nDeterminant of 3 x 3 Matrix:");

        System.out.println(findDeterminant3x3(matrix3));

        System.out.println("\nInverse of 3 x 3 Matrix:");

        displayMatrix(inverse3x3(matrix3));
    }
}