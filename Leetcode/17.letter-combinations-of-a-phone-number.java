class Solution {
    public List<String> letterCombinations(String digits) {
        if(digits.isEmpty()) return new ArrayList<>();
        List<String> ans = new ArrayList<>();
        dfs(digits,0,new StringBuilder(),ans);
        return ans;
    }
    private static final String[] letters = {"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
    private void dfs(String digits, int index, StringBuilder sb, List<String> ans){
        if(index==digits.length()){
            ans.add(sb.toString());
            return;
        } 
        for(char c : letters[digits.charAt(index)-'0'].toCharArray()){
            sb.append(c);
            dfs(digits,index+1,sb,ans);
            sb.deleteCharAt(sb.length()-1);
        }
    }
}