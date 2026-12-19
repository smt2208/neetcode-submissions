class Solution {
    public void rotate(int[][] matrix) {
        int l=matrix.length;
        //diagonal never moves so no use to focus on the diagonal
        for(int i=0;i<l;i++){
            for(int j=i+1;j<l;j++){
                //we will do swapping of the non diagonal elements
                int temp=matrix[i][j];
                matrix[i][j]=matrix[j][i]; 
                matrix[j][i]=temp;
            }
        }
        //now go to each row and reverse the rows
        // Step 2: Flip the matrix horizontally (reverse each row)
        for (int r = 0; r < l; r++) { // going through each row
            for (int c = 0; c < l / 2; c++) {
                int temp = matrix[r][c];
                matrix[r][c] = matrix[r][l - 1 - c];
                matrix[r][l - 1 - c] = temp;
            }
        }
    }
}
