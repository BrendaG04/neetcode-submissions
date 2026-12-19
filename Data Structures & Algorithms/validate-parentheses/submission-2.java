class Solution {
    public boolean isValid(String s) {
        
        Stack <Character> stack= new Stack<>();
        java.util.Map<Character,Character> closetoOpen = new java.util.HashMap<>();
        closetoOpen.put(')','(');    
        closetoOpen.put(']', '[');    
        closetoOpen.put('}','{');    

        for (char a : s.toCharArray()){
            if (closetoOpen.containsKey(a)){
                if (!stack.isEmpty() && stack.peek()==closetoOpen.get(a)){
                    stack.pop();
                }
                else {
                    return false;
                }
            }else {
                stack.push(a);
            }
        }
        return stack.isEmpty();
    }
}
