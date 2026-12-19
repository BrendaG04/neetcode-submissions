class Solution {
    public int removeElement(int[] nums, int val) {
        
        int l = 0 ;
        int r = 0 ;
        
        while (r < nums.length){
            if (nums[r] != val){
                int temp = nums[r];
                nums[r] = nums[l];
                nums[l] = temp;
                l++;
            }
            r++;
        }
        return l;
    }
}