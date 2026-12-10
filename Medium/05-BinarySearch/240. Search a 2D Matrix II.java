class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
         if(matrix == null || matrix.length < 1 || matrix[0].length <1) {
            return false;
        }
        // top to bottm
        int m=matrix.length;
        // left to right
         int n=matrix[0].length;
         int row=0; int col=n-1;
         while(row<m&&col>=0){
            if(matrix[row][col]==target){
                return true;
            }else if(matrix[row][col]<target){
               row++;
            }else{
                col--;
            }
         }
        return false;
    }
}
