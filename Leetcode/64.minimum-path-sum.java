class Solution {
    public int minPathSum(int[][] grid) {
        int R = grid.length, C = grid[0].length;
        for(int row = 0;row<R; row++){
            for(int col = 0;col<C;col++){
                if(row>0 && col>0){
                    grid[row][col] += Math.min(grid[row-1][col], grid[row][col-1]);
                }
                else if(row>0){
                    grid[row][0]+= grid[row-1][0];
                }
                else if(col>0){
                    grid[0][col] += grid[0][col-1];
                }
            }
        }
        return grid[R-1][C-1];

    }
}