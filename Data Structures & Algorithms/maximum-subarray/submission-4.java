class Solution {
    public int maxSubArray(int[] nums) {
        

        int globalMax = nums[0];
        int currMax =  0;

        for (int num : nums){
            currMax = Math.max(currMax, 0);
            currMax += num;
            globalMax = Math.max(globalMax, currMax);
        }
        return globalMax;
    }
}
