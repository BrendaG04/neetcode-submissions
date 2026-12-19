class Solution {
    public boolean isValid(String s) {
        
        //convert s to char array
        char [] cA = s.toCharArray();
        Stack<Character> stack = new Stack<>();

        for (char c : cA){
            //push all opening nto stack
            if (c == '(' || c == '[' || c == '{'){
                stack.push(c);
            }else {
                //check if empty
                if (stack.isEmpty()){
                    return false;
                }
                char top = stack.pop();
                //If c == ')', then top must be '(' If not, it's a mismatch → return false
                if ((c == ')' && top != '(')||
                    (c == ']' && top != '[') ||
                    (c == '}' && top != '{')){
                    return false;
                }

            }
        }

        return stack.isEmpty();

    }
}
