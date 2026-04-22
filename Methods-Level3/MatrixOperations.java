class MatrixOperations {

    public static int[][] generateMatrix(int rows, int columns) {

        int[][] matrix = new int[rows][columns];

        for (int i = 0; i < rows; i++) {

            for (int j = 0; j < columns; j++) {

                matrix[i][j] = (int)(Math.random() * 10);
            }
        }

        return matrix;
    }

    public static int[][] addMatrix(int[][] a, int[][] b) {

        int rows = a.length;

        int columns = a[0].length;

        int[][] result = new int[rows][columns];

        for (int i = 0; i < rows; i++) {

            for (int j = 0; j < columns; j++) {

                result[i][j] = a[i][j] + b[i][j];
            }
        }

        return result;
    }

    public static int[][] subtractMatrix(int[][] a, int[][] b) {

        int rows = a.length;

        int columns = a[0].length;

        int[][] result = new int[rows][columns];

        for (int i = 0; i < rows; i++) {

            for (int j = 0; j < columns; j++) {

                result[i][j] = a[i][j] - b[i][j];
            }
        }

        return result;
    }

    public static int[][] multiplyMatrix(int[][] a, int[][] b) {

        int rows = a.length;

        int columns = b[0].length;

        int[][] result = new int[rows][columns];

        for (int i = 0; i < rows; i++) {

            for (int j = 0; j < columns; j++) {

                for (int k = 0; k < b.length; k++) {

                    result[i][j] += a[i][k] * b[k][j];
                }
            }
        }

        return result;
    }

    public static void displayMatrix(int[][] matrix) {

        for (int i = 0; i < matrix.length; i++) {

            for (int j = 0; j < matrix[i].length; j++) {

                System.out.print(matrix[i][j] + "\t");
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        int[][] a = generateMatrix(2, 2);

        int[][] b = generateMatrix(2, 2);

        System.out.println("Matrix A:");

        displayMatrix(a);

        System.out.println("\nMatrix B:");

        displayMatrix(b);

        System.out.println("\nAddition:");

        displayMatrix(addMatrix(a, b));

        System.out.println("\nSubtraction:");

        displayMatrix(subtractMatrix(a, b));

        System.out.println("\nMultiplication:");

        displayMatrix(multiplyMatrix(a, b));
    }
}