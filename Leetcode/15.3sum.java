class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        // for(int i = 0;i<nums.length;i++){
        //     for(int j = 0;j<nums.length;j++){
        //         for(int k = 0;k<nums.length;k++){
        //             Integer[] arr = new Integer[] {nums[i],nums[j],nums[k]};
        //             if(i!=j && i!=k && j!=k && arr[0]+arr[1]+arr[2]==0){
        //                 List<Integer> list = Arrays.asList(arr);
        //                 Collections.sort(list);
        //                 if(!result.contains(list)) result.add(list);
        //             }
        //         }
        //     }
        // }
        Arrays.sort(nums);
        for(int i = 0;i+2<nums.length;i++){
            if(i > 0 && nums[i] == nums[i-1]) continue;
            int left = i+1;
            int right = nums.length-1;
            while(left<right){
                int sum = nums[i]+nums[left]+nums[right];
                if(sum==0){
                    result.add(Arrays.asList(nums[i], nums[left++], nums[right--]));
                    while(left<right && nums[left]==nums[left-1]) left++;
                    while(left<right && nums[right]==nums[right+1]) right--;
                }
                else if(sum<0) left++;
                else right--;
            }
        }
        return result;
    }
}