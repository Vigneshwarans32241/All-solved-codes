class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int[][] grid = new int[text1.length()+1][text2.length()+1];
        for(int row = 0;row<text1.length();row++){
            for(int col = 0;col<text2.length();col++){
                grid[row+1][col+1] = text1.charAt(row)==text2.charAt(col) ? 1+grid[row][col] : Math.max(grid[row][col+1],grid[row+1][col]);
            }
        }
        return grid[text1.length()][text2.length()];

    }
}