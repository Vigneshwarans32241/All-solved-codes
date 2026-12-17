class Solution {
    public String replaceDigits(String s) {
        StringBuilder ans = new StringBuilder();
        for(int i = 0;i<s.length();i++){
            char c = s.charAt(i);
            if(Character.isDigit(c)) ans.append((char)(s.charAt(i-1)+(c-'0')));
            else ans.append(c);
        }
        return ans.toString();
    }
}