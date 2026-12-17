class Solution {
    public boolean isAnagram(String s, String t) {
        char[] chars = s.toCharArray();
        Arrays.sort(chars);
        char[] chars1 = t.toCharArray();
        Arrays.sort(chars1);
        return Arrays.equals(chars,chars1);        
    }
}