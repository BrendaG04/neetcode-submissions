class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:

        myDict = {}

        for i in range(len(nums)):
            lookin = target - nums[i]
            if lookin in myDict:
                return [myDict[lookin], i]
            myDict[nums[i]] = i




        