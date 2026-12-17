class Solution {
    public long maxProduct(int[] nums) {
        int N = nums.length;
        int big1 = Integer.MIN_VALUE; int big2 = Integer.MIN_VALUE;
        for(int i = 0;i<N;i++){
            int num = nums[i];
            if(num<0) num*=-1;
            if(num>=big1){
                big2 = big1;
                big1 = num;
            }
            if(num>=big2 && num<big1) big2 = num;
        }
        System.out.println(big1);
        System.out.println(big2);
        return (long) big1*big2*100000;
    }
}