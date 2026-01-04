package unit1.array;

public class Calculation {
	
	public static void main(String[] args) {
		
		int mat1[][] =  {{33,44},{88,99}};
		int mat2[][] =  {{12,23},{34,45}};
		
		int mat3[][] = new int[2][2];
		
		//addition
		for(int i=0; i<2; i++) {
			for(int j=0; j<2; j++) {
				
				mat3[i][j] = mat1[i][j] + mat2[i][j];
				
				System.out.print(mat3[i][j]+" ");
			}
			System.out.println();
		}
		
	}

}
