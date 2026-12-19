import java.util.Random;

public class matrix_ops {
    int[][] matrix;

    public void generateMatrix(){
        Random random = new Random();
        matrix = new int[4][4];

        for (int i = 0; i < 4 ; i++){
            for (int j = 0; j < 4; j++){
                matrix[i][j] = random.nextInt(11);
            }
        }
    }

    public int[][] minorMatrix(int row, int col) {
        int[][] minor = new int[3][3];
        int r = 0;
        for (int i = 0; i < 4; i++) {
            if (i == row) continue;
            int c = 0;
            for (int j = 0; j < 4; j++) {
                if (j == col) continue;
                minor[r][c] = matrix[i][j];
                c++;
            }
            r++;
        }
        return minor;
    }
    public int determinant3x3(int[][] mat){
        int det = mat[0][0]*(mat[1][1] * mat[2][2] - mat[1][2] * mat[1][2])
                - mat[0][1]*(mat[1][0] * mat[2][2] - mat[1][2] * mat[2][0])
                + mat[0][2]*(mat[1][0] * mat[2][1] - mat[1][1] * mat[2][0]);

        return det;
    }

    public int determinant(){
        int det = 0;

        for (int i = 0; i < 4 ; i++){
            int[][] minor = minorMatrix(0,i);

            int temp = determinant3x3(minor);
            if(i % 2 == 0){
                det += matrix[0][i] * temp;
            }
            else{
                det -= matrix[0][i] * temp;
            }
        }
        return det;
    }

    public int getk(){
        return determinant() % 26;
    }
}
