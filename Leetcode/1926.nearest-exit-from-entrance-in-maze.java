class Solution {
    public int nearestExit(char[][] maze, int[] entrance) {
        int R = maze.length, C = maze[0].length;
        Queue<int[]> queue = new ArrayDeque<>();
        queue.offer(new int[]{entrance[0],entrance[1],0});
        maze[entrance[0]][entrance[1]]='+';
        while(!queue.isEmpty()){
            int[] curr = queue.poll();
            int x = curr[0],y = curr[1],dist = curr[2];
            int[] dx = {-1,1,0,0}, dy = {0,0,-1,1};
            for(int d = 0;d<4;d++){
                int nx = x+dx[d], ny = y+dy[d];
                if(nx<0 || ny<0 || nx>=R || ny>=C) continue;
                if(maze[nx][ny]!='.') continue;
                if(nx==0 || ny==0 || nx==R-1 || ny==C-1)
                {
                    return dist+1;
                }
                maze[nx][ny] = '+';
                queue.offer(new int[]{nx,ny,dist+1});
                
            }
        }
        return -1;

    }
}