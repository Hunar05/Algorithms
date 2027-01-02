//Matrxi multiplication using reccursion :- 

/*public class Recursion11 {

static void MatrixMultiplication(int [][] A,int [][] B,int[][] result,int i,int j,int k){
    
    int rowA = A.length;
    int colA = A[0].length;
    int rowB = B.length;
    int colB = B[0].length;
    
    if (i>=rowA) {
        return;
    }
    if (j>=colB) {
        MatrixMultiplication(A, B,result, i+1, 0, 0);
        return;
    }
    if (k>=colA) {
        MatrixMultiplication(A, B,result, i, j+1, 0);
        return;
    }
    
    result[i][j] += A[i][k] * B[k][j];

    MatrixMultiplication(A, B,result, i, j, k+1);
}   

static void printMatrix(int [][] Matrix){

    for (int[] row : Matrix) {
        for (int elem : row) {
            System.out.print(elem+" ");
        }
        System.out.println();
    }
}
public static void main(String[] args) {
   int [][] A ={
        {10,20},
        {30,40}
    };

    int [][] B = {
        {1,0},
        {0,1}
    };

    int rowA = A.length;
    int colA = A[0].length;
    int rowB = B.length;
    int colB = B[0].length;

    int [][] result = new int[rowA][colB];

    MatrixMultiplication(A, B, result, 0, 0, 0);

    printMatrix(result);
}
}*/
