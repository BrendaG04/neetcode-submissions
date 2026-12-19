class Solution {
    public int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0, 1); // base case: empty prefix

        int currSum = 0;
        int count = 0;

        for (int num : nums) {
            currSum += num;

            if (prefixCount.containsKey(currSum - k)) {
                count += prefixCount.get(currSum - k);
            }

            prefixCount.put(currSum, prefixCount.getOrDefault(currSum, 0) + 1);
        }
        return count;
    }
}
