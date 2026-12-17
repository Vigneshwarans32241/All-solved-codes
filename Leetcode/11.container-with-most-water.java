class Solution {
    public int maxArea(int[] height) {
        int left = 0;
        int area = 0;
        int right = height.length-1;
        while(left<right){
            int minheight = Math.min(height[left],height[right]);
            area = Math.max(area,minheight*(right-left));
            if(height[left]<=height[right]) ++left;
            else --right;
        }
        return area;
    }
}