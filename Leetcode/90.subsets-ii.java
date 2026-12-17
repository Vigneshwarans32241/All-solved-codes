class Solution {
    public List<List<Integer>> result = new ArrayList<>();
    public void sumarr(int index,int[] nums,List<Integer> list,List<List<Integer>> result){
            if(index>=nums.length){
                if(!result.contains(new ArrayList<>(list))) result.add(new ArrayList<>(list));
                // System.out.println(list);
                return;
            }
            list.add(nums[index]);
            sumarr(index+1,nums,list,result);
            list.remove(list.size()-1);
            sumarr(index+1,nums,list,result);
        }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<Integer> list = new ArrayList<>();
        sumarr(0,nums,list,result);
        return result;
    }
}