
public class MatrixMultiplication {

	public static void main(String[] args) {
		
		int [][] matrixA = {
				{1, 2, 3},
				{4, 5, 6}
		};
		
		int [][] matrixB = {
				{7, 8},
				{9, 10},
				{11, 12}
		};
		
		int [][] result = multiplyMatrices(matrixA, matrixB);
		System.out.println("Result of Matrix Multiplication: ");
		printMatrix(result);
	}
	
	public static int [][] multiplyMatrices(int [][] A, int [][] B){
		
		int rowsA = A.length;
		int colsA = A[0].length;
		int rowsB = B.length;
		int colsB = B[0].length;
		
		if (colsA != rowsB) {
			throw new IllegalArgumentException("Invalid matrix dimentions for multiplication");
		}
		
		int [][] result = new int[rowsA][colsB];
		for (int i = 0; i < rowsA; i++) {
			for (int j = 0; j < colsB; j++) {
				for (int k = 0; k < colsA; k++ ) {
					result [i][j] += A [i][k] * B [k][j];
				}
			}
		}
		return result;
	}
	
	public static void printMatrix(int [][] matrix) {
		for (int [] row : matrix) {
			for (int val : row) {
				System.out.print(val + " ");
			}
			System.out.println();
		}
	}
}