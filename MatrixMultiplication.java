public class MatrixMultiplication{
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

    for (int i = 0; i < rowA; i++) {
        for (int j = 0; j < colB; j++) {
            for (int k = 0; k < colA; k++) {
                result[i][j] += A[i][k] * B[k][j];
            }
        }
    }

    for (int [] row : result) {
        for (int elem : row) {
            System.out.print(elem+" ");
        }
        System.out.println();
    }

}
}

