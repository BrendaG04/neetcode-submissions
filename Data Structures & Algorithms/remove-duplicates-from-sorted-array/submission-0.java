class Solution {
    public int removeDuplicates(int[] nums) {
        
        int l = 0 ;
        int r = 1 ;


        while (r < nums.length){
            if (nums[r] == nums[l]){
                r++;
            } else {
                int temp = nums[r];
                l++;
                nums[l] = nums[r] ;
                r++;
            }
        }
        return l + 1;
    }
}