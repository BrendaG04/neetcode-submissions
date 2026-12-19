class Solution {
    public boolean isValid(String s) {
        
        Stack<Character> stack = new Stack<>();
        char [] cA = s.toCharArray();
        for (char c : cA){
            if (c == '(' || c=='[' || c=='{'){
                stack.push(c);
            }else{
                if (stack.isEmpty()){
                    return false;
                }

                char top = stack.pop();
                if ((c == ')' && top != '(') ||
                    (c == ']' && top != '[') ||
                    (c == '}' && top != '{')){
                        return false;
                }
        }
    }
            return stack.isEmpty();
}
}
