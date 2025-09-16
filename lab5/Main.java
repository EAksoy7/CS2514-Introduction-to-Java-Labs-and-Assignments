import java.util.Arrays;

public class Main {

	static int part1(int[] arr){
		// Method to find the number of elements in an array. Kind of a stupid method, but it's what they want.

		return arr.length;
	
	}

	static float part2(int[] arr){
		// Method to return average of elements in integer array
		float avg= 0, len;

		for(int i : arr){
			avg += i;
		}

		len = (float) arr.length;

		return avg / len;
	}

	static int[][] part3(int[][] arr1, int[][] arr2){
		// Method to add 2 3x3 matrices

		// Error checking
		if (arr1.length != arr2.length || arr1[0].length != arr2[0].length){
			System.out.println("Input matrices must be of same size in both dimmensoions");
		}
		if (arr1.length != 3 || arr1[0].length != 3){
			System.out.println("Matrices must be 3x3");
		}

		// Initialize variables
		int[][] ret_arr = {{0,0,0},{0,0,0},{0,0,0}};
		int i, j;

		for(i = 0; i < ret_arr.length; i++){
			for(j = 0; j < ret_arr[0].length; j++){
				ret_arr[i][j] = arr1[i][j] + arr2[i][j];
			}
		}

		return ret_arr;
	}

	static int[][] part4(int[][] mat1){
		// Method to find the transpose of a 2D matrix

		int[][] ret_mat = new int[mat1.length][mat1[0].length];
		int coli, rowi;

		for (coli = 0; coli < mat1[0].length; coli++){
			for (rowi = 0; rowi <mat1.length; rowi++){
				ret_mat[coli][rowi] = mat1[rowi][coli];
			}
		}
		
		return ret_mat;
	}

	static void part5_1(int[][][] mat1){
		// A program to print a 3D matirx
		int i, j;
		
		for (i = 0; i < mat1.length; i++){
			System.out.println("Layer "+ (i + 1));
			for (j = 0; j < mat1[0].length; j++){
				System.out.println(Arrays.toString(mat1[i][j]));
			}
		}
	}

	static int[] part5_2(int[][][] mat1, int n){
		// A program to search an unsorted 3D integer matrix for a value, returns coordinates if found	
		int i,j,k;

		for(i = 0; i < mat1.length; i++){
			for(j = 0; j < mat1[0].length; j++){
				for(k = 0; k < mat1[0][0].length; k++){
					if(mat1[i][j][k] == n){
						int[] coordinates = {i, j, k};
						return coordinates;
					}
				}
			}
		}
		return null;
	}

	public static void main(String[] args){
		int[] arr1 = {1, 2, 3};
		int[][] mat1 = {{1,2,3},{4,5,6},{7,8,9}};
//		System.out.println(part1(arr1));	
//		System.out.println(part2(arr1));
//		int[][] mat2 = part3(mat1, mat1);
//		System.out.println(Arrays.deepToString(mat3));	
//		System.out.println(Arrays.deepToString(part4(mat1)));
		int[][][] mat3 =	{{{1,2,3},{4,5,6},{7,8,9}},{{11,12,13},{14,15,16},{17,18,19}},{{21,22,23},{24,25,26},{27,28,29}}}; 
//		part5_1(mat3);
		System.out.println(Arrays.toString(part5_2(mat3, 23)));
		System.out.println(Arrays.toString(part5_2(mat3, 10)));
	}

}
