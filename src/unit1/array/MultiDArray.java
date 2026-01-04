package unit1.array;

public class MultiDArray {
	
	/*
	 * ------------ MultiD-Array ------------------
	 * # use to manage data in row and column form/matrix/table form.
	 * 
	 * # syntax :
	 * 
	 *    data_type  array_name[][] = new data_type[row][col];
	 */
	
	public static void main(String[] args) {
		
		//create a Matrix of size 2x2
		
		//create array
		int mat[][] = new int[2][2];
		//write data
		
		 for(int i=0; i<2; i++) {
			  for(int j=0; j<2; j++) {
				  mat[i][j] = 400;
			  }
		 }
		
		//read data
		for(int i =0 ; i<2; i++) {
			for(int j=0; j<2; j++) {
				System.out.print(mat[i][j]+" ");
			}
			System.out.println();
		}
	}

}
