class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> map = new HashMap<>();
        int N = nums.length;
        for(int i = 0;i<N;i++) map.put(nums[i],i);
        for(int i = 0;i<operations.length;i++){
            map.put(operations[i][1],map.get(operations[i][0]));
            map.remove(operations[i][0]);
        }
        int[] ans = new int[N];
        for(int n : map.keySet()) ans[map.get(n)] = n; 
        return ans;
    }
}