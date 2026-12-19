class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        //O(n) time & space
        //Target 
        // 1index + 2index = target (bigger #)
        // target - 1index = 2index (complement)
        // if complement is a match (duplicate)
        //  return indexes

        HashMap<Integer , Integer> map = new HashMap<>();

        for (int i=0 ; i < nums.length ; i ++){
            int complement = target - nums[i];
            if (map.containsKey(complement)){
                return new int[]{map.get(complement),i};
            }   
            map.put(nums[i],i);
        }
        return new int[]{};
    }
}
