class Solution:
    def maxSubArray(self, nums: List[int]) -> int:
        
        globalMax  = nums[0];
        currSum  = 0;

        for num in nums:
            currSum = max (currSum , 0)
            currSum += num
            globalMax = max(globalMax, currSum)
        return globalMax