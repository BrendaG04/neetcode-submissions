class Solution {
    public int findMin(int[] nums) {
        

        int currMin = nums[0];
        int min = Integer.MAX_VALUE;

        for (int num : nums){
            currMin = num;
            min = Math.min(currMin, min);
        }
        return min;
    }
}
