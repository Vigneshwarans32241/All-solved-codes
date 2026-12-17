class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();
        char[][] board = new char[n][n];
        for(int index = 0;index<n;index++){
            Arrays.fill(board[index],'.');
        }
        dfs(n,0,new boolean[n],new boolean[2*n-1], new boolean[2*n-1],board,ans);
        return ans;
    }
    private void dfs(int n,int row,boolean[] cols,boolean[] diag1, boolean[] diag2,char[][] board,List<List<String>> ans){
        if(row==n){
            ans.add(construct(board));
        }
        for(int col = 0;col<n;col++){
            if(cols[col] || diag1[col+row] || diag2[n-1-row+col]) continue;
            board[row][col] = 'Q';
            cols[col]=diag1[col+row]=diag2[n-1-row+col]=true;
            dfs(n,row+1,cols,diag1,diag2,board,ans);
            board[row][col] = '.';
            cols[col]=diag1[col+row]=diag2[n-1-row+col]=false;
        }
    }
    private List<String> construct(char[][] board){
        List<String> boards = new ArrayList<>();
        for(int index = 0;index<board.length;index++){
            boards.add(String.valueOf(board[index]));
        }
        return boards;
    }
}