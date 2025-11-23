
public class ArraySearch {

	public static void main(String[] args) {
		
		int [][] matrix = {
				{11, 22, 33},
				{41, 52, 63},
				{77, 88, 99},
				{2,   4,  6},
				{50, 150, 300}
				
		};
		
		int searchValue = 6;
		int[] position = findElement(matrix, searchValue);
		
		if(position !=null) {
			System.out.println("Element " + searchValue + " found at(" + position[0] + ", " + position[1] +")");
		}
		else {
			System.out.println("Element " + searchValue + " not found.");
		}
	}
	
	public static int[] findElement(int[][] matrix, int value) {
		for (int i = 0; i < matrix.length; i++) {
			for (int j = 0; j < matrix[i].length; j++) {
				if (matrix[i][j] == value) {
					return new int[] {i, j};
				}
			}
		}
		return null;
	}

}
