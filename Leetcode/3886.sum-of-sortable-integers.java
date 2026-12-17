class Solution {
    public int sortableIntegers(int[] nums) {
        int n = nums.length;
        int ans = 0;
        for (int k = 1; k <= n; k++) {
            if (n % k != 0) continue;
            if (check(nums, k)) ans += k;
        }
        return ans;
    }

    private boolean check(int[] a, int k) {
        int n = a.length;
        int prevMax = Integer.MIN_VALUE;
        for (int s = 0; s < n; s += k) {
            int desc = 0;
            int mn = Integer.MAX_VALUE, mx = Integer.MIN_VALUE;
            for (int j = 0; j < k; j++) {
                int cur = a[s + j];
                int nxt = a[s + (j + 1) % k];
                if (cur > nxt) desc++;
                mn = Math.min(mn, cur);
                mx = Math.max(mx, cur);
            }
            if (desc > 1) return false;
            if (mn < prevMax) return false;
            prevMax = mx;
        }
        return true;
    }
}