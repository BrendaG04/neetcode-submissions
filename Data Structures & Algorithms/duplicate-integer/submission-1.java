class Solution {
    public boolean hasDuplicate(int[] nums) {
 

        HashSet<Integer> map= new HashSet<>();


        for (int i = 0 ; i < nums.length ; i++){
            int target = nums[i];
            if (map.contains(target)){
                return true;
            }
            map.add(nums[i]);
        }
        return false;
    }
}
