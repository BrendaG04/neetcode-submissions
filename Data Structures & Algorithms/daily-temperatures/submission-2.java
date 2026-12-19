class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] result = new int[n];
        Stack<Integer> stack = new Stack<>(); // stores indices

        for (int i = 0; i < n; i++) {
            // Pop all indices with lower temperature
            while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                int idx = stack.pop();
                result[idx] = i - idx; // days until warmer
            }
            stack.push(i); // add current index to stack
        }

        // remaining indices in stack have no warmer day, result stays 0
        return result;
    }
}
