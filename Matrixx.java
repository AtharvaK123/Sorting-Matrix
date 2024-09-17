import java.io.*;

public class Matrixx{

	public Matrixx(){
		File file = new File("matrix.txt");

		try{
			BufferedReader reader = new BufferedReader(new FileReader(file));
			String temp;
			while((temp=reader.readLine())!=null){

				temp = temp.substring(2,temp.length()-2);
				String[] lines=temp.split("}}\t\\{\\{");


				System.out.print("Matrix 1: \n");
				int[][] mat1 = matrixMaker(lines[0]);
				for(int i = 0; i < mat1.length; i++){
					for(int j = 0; j < mat1[0].length; j++){
						System.out.print(mat1[i][j] + "\t");
					}
					System.out.println();
				}

				System.out.print("\nMatrix 2: \n");
				int[][] mat2 = matrixMaker(lines[1]);
				for(int i = 0; i < mat2.length; i++){
					for(int j = 0; j < mat2[0].length; j++){
						System.out.print(mat2[i][j] + "\t");
					}
					System.out.println();
				}

				System.out.print("\nSum: \n");
				if(mat1.length == mat2.length){
					for(int i = 0; i < mat1.length; i++){
						for(int j = 0; j < mat1[0].length; j++){
							System.out.print(mat1[i][j] + mat2[i][j] + "\t");
						}
						System.out.println();
					}
				}
				else System.out.println("Sum not possible.\n");

				System.out.print("\nDifference: \n");
				if(mat1.length == mat2.length){
					for(int i = 0; i < mat1.length; i++){
						for(int j = 0; j < mat1[0].length; j++){
							System.out.print(mat1[i][j] - mat2[i][j] + "\t");
						}
						System.out.println();
					}
				}
				else System.out.println("Difference not possible.\n");

				System.out.print("\nProduct: \n");

				for(int i = 0; i < mat1.length; i++){
					for(int j = 0; j < mat1[0].length; j++){
						try{
							System.out.print(mat1[i][j] * mat2[i][j] + "\t");
						}catch(ArrayIndexOutOfBoundsException ee){
							System.out.print("");
						}
					}
					System.out.println();
				}


			}
		}catch(Exception e){
			System.out.print(e);
		}
	}

	public int[][] matrixMaker(String str){
		String[] rows = str.split("},\\{");
		int numCols = rows[0].split(",").length;
		int[][] matrix = new int[rows.length][numCols];

		for(int i = 0; i < matrix.length; i ++){
			String[] row = rows[i].split(",");
			for(int j = 0; j < matrix[0].length; j++){
				matrix[i][j] = Integer.parseInt(row[j]);
			}
		}

		return matrix;
	}

	public static void main(String[]args){
		Matrixx r = new Matrixx();
	}
}