class Solution {
    public List<List<Integer>> findSubsequences(int[] nums) {
        List<List<Integer>> ans = new LinkedList<>();
        dfs(0,ans,nums,new LinkedList<>());
        return ans;
    }
    private void dfs(int index,List<List<Integer>> ans, int[] nums, LinkedList<Integer> temp){
        if(temp.size()>1){
            ans.add(new LinkedList<>(temp));
        }
        Set<Integer> taken = new HashSet<>(); 
        for(int i = index;i<nums.length;i++){
            if(taken.contains(nums[i])) continue;
            if(temp.isEmpty() || nums[i]>=temp.getLast()) {
                taken.add(nums[i]);
            temp.addLast(nums[i]);
            dfs(i+1,ans,nums,temp);
            temp.removeLast();
            }
        }
    }
}