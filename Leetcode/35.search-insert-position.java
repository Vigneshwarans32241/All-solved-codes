class Solution {
    public int searchInsert(int[] nums, int target) {
        for(int i = 0;i<nums.length;i++){
            if(nums[i]==target) return i;
        }
        int newarr[] = new int[nums.length+1];
        System.arraycopy(nums,0,newarr,0,nums.length);
        newarr[nums.length] = target;
        Arrays.sort(newarr);
        for(int i = 0;i<newarr.length+1;i++){
            System.out.println(newarr[i]);
            if(newarr[i]==target) return i;
        }
        System.out.print(target);
        return 1;
    }
}