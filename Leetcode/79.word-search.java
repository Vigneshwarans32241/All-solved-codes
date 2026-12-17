class Solution {
    public boolean dfs(int row,int col,int R,int C,char[][] board,String word,int itm){
        if(itm==word.length()) return true;
        int[] dx = {0,0,-1,1};
        int[] dy = {1,-1,0,0};
        char temp = board[row][col];
        board[row][col] = '.';
        for(int diff = 0;diff<4;diff++){
            int nx = row+dx[diff];
            int ny = col+dy[diff];
            if(nx<0 || ny<0 || nx>=R || ny>=C) continue;
            if(word.charAt(itm)==board[nx][ny]){
                if(dfs(nx,ny,R,C,board,word,itm+1)){
                    return true;
                }
            }
        }
        board[row][col] = temp;
        return false;
    }
    public boolean exist(char[][] board, String word) {
        int R = board.length;
        int C = board[0].length;
        for(int row = 0;row<R;row++){
            for(int col = 0;col<C;col++){
                if(word.charAt(0)==board[row][col]){
                    if(dfs(row,col,R,C,board,word,1))return true;
                }
            }
        }
        return false;
    }
}