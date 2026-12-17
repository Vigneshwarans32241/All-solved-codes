class Solution {
    public int latestDayToCross(int row, int col, int[][] cells) {
        int R = row, C = col;
        int[] dx = {-1,0,1,-1,1,-1,0,1};
        int[] dy = {-1,-1,-1,0,0,1,1,1};
        int[] setarr = new int[R*C+2];
        for(int i = 0; i < setarr.length; i++) setarr[i] = i;
        boolean[] water = new boolean[R*C+1];
        water[0] = true;
        for(int day = 0;day<cells.length;day++){  
                int r = cells[day][0]-1;
                int c = cells[day][1]-1;
                int idx  = getCellIndex(C,r,c);
                water[idx-1] = true;
                if(c==0){
                        join(setarr,idx,0);
                    }
                if(c==C-1){
                        join(setarr,idx,R*C+1);
                }
                for(int diff = 0;diff<8;diff++){
                    int ar = r+dx[diff];
                    int ac = c+dy[diff];
                    if(ar>=0 && ac >=0 && ar<R && ac<C && water[getCellIndex(C,ar,ac)-1]){
                        join(setarr,getCellIndex(C,r,c),getCellIndex(C,ar,ac));
                    }
                }
                if(find(setarr,0)==find(setarr,R*C+1)) return day;
            }
        return cells.length;
        }
    private void join(int[] setarr,int x,int y){
        setarr[find(setarr,y)] = find(setarr,x);
    }
    private int find(int[] setarr, int i){
        if(setarr[i]!=i) setarr[i] = find(setarr,setarr[i]);
        return setarr[i];
    }
    private int getCellIndex(int C,int row,int col){
        return C*row+col+1;
    }
}