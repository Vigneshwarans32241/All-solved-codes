class Solution {
    public int minimumAverageDifference(int[] nums) {
        int N = nums.length;
        int ans = 0;
        long sum = 0;
        for(int i = 0;i<N;i++) sum+=nums[i];
        long pt = 0;
        long min = Integer.MAX_VALUE;
        for(int i = 0;i<N;i++){
            pt+=nums[i];
            long left = pt/(i+1);
            long right;
            if(i<N-1) right = (sum-pt)/((N-1)-i);
            else right = 0;
            long val = Math.abs(left-right);
            if(val<min){
                min = val;
                ans = i;
            }
            System.out.println(N-i);
            System.out.println(left+"-"+right+":"+val);
        }
        return ans; 
        // int N = nums.length;
        // long prefix[] = new long[N];
        // long suffix[] = new long[N];
        // prefix[0] = nums[0];
        // for(int i = 1;i<N;i++) prefix[i] = prefix[i-1]+nums[i];
        // suffix[N-1] = nums[N-1];
        // for(int i = N-2;i>=0;i--) suffix[i] = suffix[i+1]+nums[i];
        // int ans = 0;
        // long min = Integer.MAX_VALUE;
        // for(int i = 0;i<N;i++){
        //     long val;
        //     if(i<N-1) val = Math.abs((prefix[i]/(i+1))-((suffix[i+1])/(N-1-i)));
        //     else val = prefix[i]/(i+1);
        //     if(val<min){
        //         min = val;
        //         ans = i;
        //     }
        // }       
        // return ans;
    }
}