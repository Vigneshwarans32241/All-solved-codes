class Solution {
    public int subarraySum(int[] nums, int k) {
        int ans = 0;
        Map<Integer,Integer> count = new HashMap<>();
        int prefix = 0;
        count.put(0,1);
        for(int num: nums){
            prefix+=num;
            ans+=count.getOrDefault(prefix-k,0);
            count.put(prefix,count.getOrDefault(prefix,0)+1);
        }
        return ans;
    }
}