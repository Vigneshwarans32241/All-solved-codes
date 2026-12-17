class Solution {
    public int myAtoi(String s) {
        s = s.stripLeading();
        StringBuilder sb = new StringBuilder();
        char[] chars = s.toCharArray();
        for(int i = 0;i<chars.length;i++){
            if((chars[i] == '+' || chars[i] == '-') && sb.length()==0) sb.append(chars[i]);
            else if(!Character.isDigit(chars[i])) break;
            else{
                sb.append(chars[i]);
            }
        }
        if(sb.length()==0 || (sb.length()==1 && (sb.charAt(0)=='+' || sb.charAt(0)=='-'))) return 0;
        try{
            return Integer.parseInt(sb.toString());
        }
        catch(Exception e){
            return sb.charAt(0)=='-' ? Integer.MIN_VALUE : Integer.MAX_VALUE;
        }
    }
}