class Solution {
    public int longestSubarray(int[] nums) {
        int N = nums.length;
        if(N==0) return 0;
        int[] pre = new int[N];
        pre[0] = 1;
        int ans = 1;
        for(int i = 1;i<N;i++) {
            if(nums[i]>=nums[i-1]) pre[i] = pre[i-1]+1;
            else pre[i] = 1;  
            ans = Math.max(ans,pre[i]);
        }
        int[] suf = new int[N];
        suf[N-1] = 1;
        for(int i = N-2;i>=0;i--){
            if(nums[i]<=nums[i+1]) suf[i] = suf[i+1]+1;
            else suf[i] = 1;
        } 
        for(int i = 0;i<N;i++){
            int l,r;
            if(i>0) l = pre[i-1];
            else l = 0;
            if(i<N-1) r = suf[i+1];
            else r = 0;
            ans = Math.max(ans,Math.max(l+1,r+1));
            if(i>0 && i<N-1 && nums[i-1]<=nums[i+1]) ans = Math.max(ans,l+1+r);
            
        }
        return ans;
    }
}