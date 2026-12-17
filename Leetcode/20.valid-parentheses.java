class Solution {
    public boolean isValid(String s) {
        int N = s.length();
        Stack<Character> stack = new Stack<>();
        for(int i = 0;i<N;i++){
            char el = s.charAt(i);
            // if(el=='(' || el=='{' || el=='[') stack.push(el);
            // if(el==')' && stack.pop()!='(') return false;
            // else if(el==']' && stack.pop()!= '[') return false;
            // else if(el=='}' && stack.pop()!='{') return false;
            if(el=='(') stack.push(')');
            else if(el=='[') stack.push(']');
            else if(el=='{') stack.push('}');
            else if(stack.isEmpty() || stack.pop()!=el) return false;
        }
        return stack.isEmpty();
        // if(stack.size()>0) return false;
        // return true;
    }
}