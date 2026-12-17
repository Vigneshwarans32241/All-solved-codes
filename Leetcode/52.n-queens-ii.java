class Solution {
    int counter = 0;
    public int totalNQueens(int n) {
        char[][] board = new char[n][n];
        for(int index = 0;index<n;index++){
            Arrays.fill(board[index],'.');
        }
        dfs(n,0,new boolean[n],new boolean[2*n-1],new boolean[2*n-1],board);
        return counter;
    }
    private void dfs(int n,int row,boolean[] cols,boolean[] diag1, boolean[] diag2,char[][]board){
        if(row==n){
            counter++;
            return;
        }
        for(int col = 0;col<n;col++){
            if(cols[col] || diag1[row+col] || diag2[n-1-row+col]) continue;
            cols[col] = diag1[row+col] = diag2[n-1-row+col] = true;
            board[row][col] = 'Q';
            dfs(n,row+1,cols,diag1,diag2,board);
            cols[col] = diag1[row+col] = diag2[n-1-row+col] = false;
            board[row][col] = '.';            
        }
    }
}