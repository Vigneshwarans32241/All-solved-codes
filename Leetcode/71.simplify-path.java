class Solution {
    public String simplifyPath(String path) {
        String[] result = path.split("/");
        Stack<String> stack = new Stack<>();
        for(String str : result){
            if(str.isEmpty()||str.equals(".")){
                continue;
            }
            if(str.equals("..")){
                if(!stack.isEmpty()){
                    stack.pop();
                }
            }
            else{
                stack.push(str);
            }
        }
        return "/"+String.join("/",stack);
    }
}