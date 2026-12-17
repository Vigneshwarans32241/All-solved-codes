class Solution {
    public int minimumRecolors(String blocks, int k) {
        int count = 0;
        int maxcount = 0;
        for(int i = 0;i<blocks.length();i++){
            if(blocks.charAt(i)=='B'){
                ++count;
            }
            if(i>=k && blocks.charAt(i-k)=='B'){
                --count;
            }
            maxcount = Math.max(maxcount,count);
        }
        return k-maxcount;
        
    }
}