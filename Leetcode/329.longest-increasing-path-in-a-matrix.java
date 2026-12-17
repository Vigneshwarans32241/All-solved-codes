class Solution {
    public int dfs(int x,int y,int[][] result,int[][] matrix){
        if(result[x][y] != 0) return result[x][y];
        int R = matrix.length;
        int C = matrix[0].length;
        int[] dx = {0,0,1,-1};
        int[] dy = {-1,1,0,0};
        int max1 = 0;
        for(int i = 0;i<4;i++){
            int nx = x+dx[i];
            int ny = y+dy[i];
            if(nx<0 || ny<0 || nx>=R || ny>=C) continue;
            if(matrix[nx][ny] > matrix[x][y]){
                int len = dfs(nx, ny, result, matrix);
                max1 = Math.max(max1, len);
            }
        }
        result[x][y] = max1+1;
        return result[x][y];
    }
    public int longestIncreasingPath(int[][] matrix) {
        int R = matrix.length;
        int C = matrix[0].length;
        int max = 0;
        int[][] result = new int[matrix.length][matrix[0].length];
        for(int i = 0;i<R;i++){
            for(int j = 0;j<C;j++){
                max = Math.max(max,dfs(i,j,result,matrix));
            }
        }
        return max;
    }
}