class Solution {
    private void maxarrayleft(int[] arr,int[] height){
        arr[0] = height[0];
        for(int index = 1;index<arr.length;index++){
            arr[index] = Math.max(arr[index-1],height[index]);
        }
    }
    private void maxarrayright(int[] arr,int[] height){
        arr[height.length-1] = height[height.length-1];
        for(int index = height.length-2;index>=0;index--){
            arr[index] = Math.max(arr[index+1],height[index]);
        }
    }
    public int trap(int[] height) {
        int size = height.length;
        int trapped = 0;
        int[] left = new int[size];
        int[] right = new int[size];
        maxarrayleft(left,height);
        maxarrayright(right,height);
        for(int index = 0;index<size;index++){
            trapped+=Math.min(left[index],right[index])-height[index];
        }
        return trapped;
    }
}