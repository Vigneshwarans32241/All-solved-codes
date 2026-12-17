class Solution {
    public int largestRectangleArea(int[] heights) {
        int ans = 0;
        Deque<Integer> stack = new ArrayDeque<>();
        for(int index = 0;index<=heights.length;index++){
            while(!stack.isEmpty() && (index==heights.length || heights[index]< heights[stack.peek()])){
                int top = stack.pop();
                int h = heights[top];
                int w = stack.isEmpty() ? index : index-stack.peek()-1;
                ans = Math.max(ans,h*w);
            }
            stack.push(index);
        }
        return ans;
    }
}