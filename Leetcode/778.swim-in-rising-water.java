class Solution {
    public int swimInWater(int[][] grid) {
        int R = grid.length;
        int C = grid[0].length;
        int[] dx = {0,0,-1,1};
        int[] dy = {-1,1,0,0};
        boolean[][] seen = new boolean[grid.length][grid[0].length];
        seen[0][0] = true;
        PriorityQueue<int[]> minHeap = new PriorityQueue<>(Comparator.comparingInt(a->a[0]));
        minHeap.offer(new int[]{grid[0][0],0,0});
        int ans = grid[0][0];
        while(!minHeap.isEmpty()){
            int time = minHeap.peek()[0];
            int row = minHeap.peek()[1];
            int col = minHeap.poll()[2];
            ans = Math.max(ans,time);
            if(row==R-1 && col==C-1) break;
            for(int diff = 0;diff<4;diff++){
                int newrow = row+dx[diff];
                int newcol = col+dy[diff];
                if(newrow<0 || newcol<0 || newrow>=R || newcol>=C) continue;
                if(seen[newrow][newcol]) continue;
                minHeap.offer(new int[]{grid[newrow][newcol],newrow,newcol});
                seen[newrow][newcol] = true;
            }
        }
        return ans;
    }
}