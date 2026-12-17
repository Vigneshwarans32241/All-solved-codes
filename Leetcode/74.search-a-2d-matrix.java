class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int R = matrix.length,C = matrix[0].length;
        for(int i = 0;i<R;i++){
            for(int j = 0;j<C;j++){
                if(matrix[i][j]==target) return true;
            }
        }
        return false;
    }
}