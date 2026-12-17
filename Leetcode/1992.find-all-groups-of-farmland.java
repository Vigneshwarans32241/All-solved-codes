class Solution {
    public int[] dx = {0,0,-1,1};
    public int[] dy = {-1,1,0,0};
    public boolean[][] visited;
    public int[][] findFarmland(int[][] land) {
        int R = land.length, C = land[0].length;
        visited = new boolean[R][C];
        ArrayList<int[]> ans = new ArrayList<>();
        for(int i = 0;i<R;i++){
            for(int j = 0;j<C;j++){
                if(land[i][j]==1 && !visited[i][j]){
                    int[] step = dfs(i,j,i,j,R,C,land);
                    ans.add(new int[]{i,j,step[0],step[1]});
                }
            }
        }
        return ans.toArray(new int[0][]);
    }
    public int[] dfs(int x,int y,int maxx,int maxy,int R,int C,int[][] land){
        visited[x][y] = true;
        for(int i = 0;i<4;i++){
            int newx = x+dx[i];
            int newy = y+dy[i];
            if(newx<R && newy<C && newx>=0 && newy>=0 && !visited[newx][newy] && land[newx][newy]==1){
                if(newx>maxx) maxx = newx;
                if(newy>maxy) maxy = newy;
                return dfs(newx,newy,maxx,maxy,R,C,land);
            }
        }
        return new int[]{maxx,maxy};
    }
}