class Solution {
    private int adjislands(int row,int col,int R,int C,int[][] grid,int[][] islandnos,Map<Integer,Integer> islanddict){
        int[] dx = {0,0,-1,1};
        int[] dy = {-1,1,0,0};
        int size = 1;
        Set<Integer> seenislands = new HashSet<>();
        for(int diff = 0;diff<4;diff++){
            int nx = row+dx[diff];
            int ny = col+dy[diff];
            if(nx<0 || ny<0 || nx>=R || ny>=C) continue;
            if(grid[nx][ny]==1){
                int id = islandnos[nx][ny];
                if(!seenislands.contains(id)){
                    size+=islanddict.get(id);
                    seenislands.add(id);
                }
            }
        }
        return size;
    }
    private int dfs(int row,int col,int R,int C,int[][] grid,boolean[][] seen,int islandcount,int[][] islandnos){
        int[] dx = {0,0,-1,1};
        int[] dy = {-1,1,0,0};
        int size = 1;
        for(int diff = 0;diff<4;diff++){
            int nx = row+dx[diff];
            int ny = col+dy[diff];
            if(nx<0 || ny<0 || nx>=R || ny>=C) continue;
            if(seen[nx][ny]) continue;
            if(grid[nx][ny]==1){
                seen[nx][ny] = true;
                islandnos[nx][ny] = islandcount;
                size+=dfs(nx,ny,R,C,grid,seen,islandcount,islandnos);
            }
        }
        return size;
    }
    public int largestIsland(int[][] grid) {
        int R = grid.length,C = grid[0].length;
        boolean[][] seen = new boolean[R][C];
        int[][] islandnos = new int[R][C]; 
        int islandcount = 0;
        Map<Integer,Integer> islanddict = new HashMap<>();
        for(int row  = 0;row<R;row++){
            for(int col = 0;col<C;col++){
                if(grid[row][col]==1 && !seen[row][col]){
                    seen[row][col] = true;
                    islandcount++;
                    islandnos[row][col] = islandcount;
                    islanddict.put(islandcount,dfs(row,col,R,C,grid,seen,islandcount,islandnos));
                }
            }
        }
        int maxsize;
        if(islanddict.isEmpty()) maxsize = 0;
        else maxsize = Collections.max(islanddict.values());
        for(int row = 0;row<R;row++){
            for(int col = 0;col<C;col++){
                if(grid[row][col]==0){
                    maxsize = Math.max(maxsize,adjislands(row,col,R,C,grid,islandnos,islanddict));
                }
            }
        }
        return maxsize;
    }
}