class Solution {
    public int minOperations(int[] nums) {
        int n = nums.length;
        boolean asc = true, desc = true;
        int p = 0;
        for (int i = 0; i < n; i++) {
            int next = nums[(i + 1) % n];
            if (next != (nums[i] + 1) % n) asc = false;
            if (next != (nums[i] - 1 + n) % n) desc = false;
            if (nums[i] == 0) p = i;
        }
        int ans = Integer.MAX_VALUE;
        if (asc) {
            ans = Math.min(ans, p == 0 ? 0 : Math.min(p, n - p + 2));
        }
        if (desc) {
            ans = Math.min(ans, 1 + (n - 1 - p));
            ans = Math.min(ans, (p + 1) % n + 1);
        }
        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}