class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        
        int max = nums[0];
        int min = nums[0];

        int minC = 0;
        int maxC = 0;

        int total = 0 ;
        for (int num : nums){
            maxC = Math.max(maxC +num, num);
            minC = Math.min(minC +num, num);
            total += num;
            max = Math.max(max, maxC);
            min = Math.min(min, minC);
        }
        if (max > 0){
            return Math.max(total-min, max);
        }
        return max;
    }
}