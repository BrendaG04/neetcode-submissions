class Solution {
    public int maxSubArray(int[] nums) {
        

        int currSum = 0;
        int globalMax = nums[0];

        for (int num : nums){
            currSum = Math.max(currSum, 0);
            currSum += num;
            globalMax = Math.max(globalMax, currSum);
        }
        return globalMax;
    }
}
