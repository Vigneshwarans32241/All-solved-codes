class Solution {
    private List<List<Integer>> result = new ArrayList<>();
    public void sumarr(int index,int target, int[] nums,int curr,List<Integer> list){
        if(curr==target){
            result.add(new ArrayList<>(list));
            return;
        }
        if(index>=nums.length || curr>target) return;
        list.add(nums[index]);
        sumarr(index,target,nums,curr+nums[index],list);
        list.remove(list.size()-1);
        sumarr(index+1,target,nums,curr,list);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<Integer> list = new ArrayList<>();
        sumarr(0,target,candidates,0,list);
        return result;
    }
}