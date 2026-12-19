class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        
        int maxSum = nums[0];
        int currMax = 0;

        int minSum = nums[0];
        int currMin = 0;

        int total  = 0;

        for (int num : nums){
            currMax = Math.max(currMax + num, num);
            currMin = Math.min(currMin + num, num);
            total += num;  
            maxSum = Math.max(maxSum, currMax);  
            minSum = Math.min(minSum, currMin);    
        }
        if (maxSum > 0){
            return Math.max(maxSum, total - minSum);
        }else {
            return maxSum;
        }
    }
}