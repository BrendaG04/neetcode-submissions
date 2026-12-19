class Solution {
    public boolean isValid(String s) {
        //O(n) time we only traverse through string once
        //O(n) space worst case if it contains only opening

        //A Stack of characters is created to help track the opening parentheses ((, {, [).
        Stack <Character> sStack= new Stack<>();

        //A HashMap is used to map each closing bracket to its corresponding opening bracket. 
        //For example, ) maps to (, ] maps to [, and } maps to {.
        java.util.Map<Character, Character> closeToOpen = new java.util.HashMap<>();
        closeToOpen.put(')', '(');
        closeToOpen.put(']', '[');
        closeToOpen.put('}', '{');

        //loop through each character of s
        for (char c : s.toCharArray()){
            //if the current character is a closing parenthesis 
            //(), ], or }). If it's true, we know it's a closing bracket.
            if (closeToOpen.containsKey(c)){
                //If the stack is not empty 
                //If the last element in the stack matches 
                //the corresponding opening bracket for the current closing bracket
                if (!sStack.isEmpty() && sStack.peek() == closeToOpen.get(c)){
                    //If both conditions are true, 
                    //it means we've found a valid pair of matching parentheses. We remove the opening parenthesis from the stack using
                    sStack.pop();
                } else {
                    //If the stack is empty or the last element in the stack does not match the expected opening bracket, we return false immediately.
                    return false;
                }
            }else {
                //If the current character is not a closing parenthesis (i.e., it's an opening bracket), 
                //we simply push it onto the stack. This means we are still waiting for a corresponding closing bracket later in the string.
                sStack.push(c);
            }
        }
        //if stack is empty it means all were matched
        return sStack.isEmpty();
    }
}
