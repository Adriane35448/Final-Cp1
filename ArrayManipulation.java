public class ArrayManipulation {

    public static void main(String[] args) {
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        System.out.println("Original Matrix:");
        printMatrix(matrix);
        System.out.println();

 
        matrix[1][2] = 25;
        
        System.out.println("Modified element at the second row and third column:");
        
        printMatrix(matrix);
        
        System.out.println();

        

        matrix = addRow(matrix, new int[]{10, 11, 12});
        
        System.out.println("Added a new row at 4th row:");
        
        printMatrix(matrix);
        
        System.out.println();

        
        

        matrix = deleteColumn(matrix, 1);
        
        System.out.println("After deleting column 2 (index 1):");
        
        printMatrix(matrix);
    }

    
    
    public static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }

    public static int[][] addRow(int[][] matrix, int[] newRow) {
        int[][] newMatrix = new int[matrix.length + 1][newRow.length];
        // Copy existing rows
        for (int i = 0; i < matrix.length; i++) {

            int len = Math.min(matrix[i].length, newRow.length);
            for (int j = 0; j < len; j++) {
                newMatrix[i][j] = matrix[i][j];
            }

        }

        newMatrix[matrix.length] = newRow.clone();
        return newMatrix;
    }

    public static int[][] deleteColumn(int[][] matrix, int columnToDelete) {
        if (matrix == null || matrix.length == 0) {
            return matrix;
        }
        // columnToDelete index. If rows have variable lengths, rows shorter than or equal to columnToDelete will be copied as-is.
        int[][] newMatrix = new int[matrix.length][];
        for (int i = 0; i < matrix.length; i++) {
            int oldCols = matrix[i].length;
            if (columnToDelete < 0 || columnToDelete >= oldCols) {
                // columnToDelete not present in this row: copy the row as-is
                newMatrix[i] = matrix[i].clone();
                continue;
            }
            newMatrix[i] = new int[oldCols - 1];
            int newColIndex = 0;
            for (int j = 0; j < oldCols; j++) {
                if (j == columnToDelete) continue;
                newMatrix[i][newColIndex++] = matrix[i][j];
            }
        }
        return newMatrix;
    }
}