class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:

        numsCopy = []
        for i, num in enumerate(nums):
            numsCopy.append([num, i])

        numsCopy.sort()
        i = 0;
        j = len(nums) - 1

        while (i < j):
            cur = numsCopy[i][0] + numsCopy[j][0]
            if cur == target:
                return [min(numsCopy[i][1], numsCopy[j][1]),
                        max(numsCopy[i][1], numsCopy[j][1])]
            elif cur < target:
                i += 1
            else:
                j -= 1
        return []





        