class Solution {
    public int orangesRotting(int[][] grid) {
        int R = grid.length, C = grid[0].length;
        Queue<int[]> queue = new LinkedList<>();
        int fresh = 0,time = 0;
        for(int i = 0;i<R;i++){
            for(int j = 0;j<C;j++){
                if(grid[i][j]==1) fresh++;
                if(grid[i][j]==2){
                    queue.add(new int[] {i,j});
                }
            }
        }
        int[] dx = {-1,1,0,0};
        int[] dy = {0,0,-1,1};
        while(!queue.isEmpty() && fresh>0){
            int size = queue.size();
            for(int i = 0;i<size;i++){
            int[] curr = queue.poll();
            for(int d = 0;d<4;d++){
                int newr = curr[0]+dx[d];
                int newc = curr[1]+dy[d];
                if(newr<R && newc<C && newr>=0 && newc>=0 && grid[newr][newc]==1){
                    fresh--;
                    grid[newr][newc] = 2;
                    queue.add(new int[] {newr,newc});
                }
            }
        }
            time++;
        }
        if(fresh!=0) return -1;
        else return time;
    }
}