class Solution {
    public int subarraySum(int[] nums, int k) {
        
        Map<Integer, Integer> prefixSums = new HashMap<>();
        int counter = 0;
        int currSum = 0 ;

        prefixSums.put(0,1);

        for (int num : nums){
            currSum += num; //2 + -1 + 1 = 2 +
            int diff = currSum - k;
            counter += prefixSums.getOrDefault(diff, 0);
            prefixSums.put(currSum, prefixSums.getOrDefault(currSum, 0) + 1);
        }
        return counter;
    }
}