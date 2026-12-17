class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        if (n > t.length()) return false;
        int i0 = 0, i1 = 0;
        for (int j = 0; j < t.length() && i1 < n; j++) {
            char c = t.charAt(j);
            if (s.charAt(i1) == c) i1++;
            i1 = Math.max(i1, i0 + 1);
            if (i0 < n && s.charAt(i0) == c) i0++;
        }
        return i1 >= n;
    }
}