class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        char [] charArray = s.toCharArray();

        for (char c : charArray) {
            // If it's an opening bracket, push it
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else {
                // If it's a closing bracket, check for matching
                if (stack.isEmpty()) return false;

                char top = stack.pop();
                if ((c == ')' && top != '(') ||
                    (c == ']' && top != '[') ||
                    (c == '}' && top != '{')) {
                    return false;
                }
            }
        }

        return stack.isEmpty(); // Return true only if all brackets matched
    }
}