class Solution {
    public long maxAlternatingSum(int[] nums) {
        int N = nums.length;
        for(int i = 0;i<N;i++) nums[i] = Math.abs(nums[i]);
        Arrays.sort(nums);
        int l = 0,r = N-1;
        long ans = 0;
        while(l<r){
            ans += nums[r]*nums[r];
            ans -= nums[l]*nums[l];
            r--;
            l++;
            System.out.println(ans);
        }
        if(N%2!=0) ans+= nums[N/2]*nums[N/2];
        return ans;
    }
}