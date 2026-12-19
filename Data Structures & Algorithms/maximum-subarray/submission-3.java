class Solution {
    public int maxSubArray(int[] nums) {
        

        int currSum = 0;
        int globalSum = nums[0];

        for (int num : nums){
            currSum = Math.max(currSum, 0);
            currSum += num;
            globalSum = Math.max(currSum, globalSum);
        }

        return globalSum;
    }
}
