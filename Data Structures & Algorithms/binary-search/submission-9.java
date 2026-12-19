class Solution {
    public int search(int[] nums, int target) {
        int l = 0;
        int r = nums.length - 1;
        int m = 0 ;
        
        // Binary search loop runs while the range is valid
        while( l <= r){
            // Calculate the middle index
            // This avoids overflow better than (l + r) / 2
            m = l + ((r - l)/2);

            // If the target is less than the middle element,
            // discard the right half
            if (nums[m] > target){
                r = m - 1;
            }
            // If the target is greater than the middle element,
            // discard the left half
            else if(nums[m] < target){
                l = m + 1;
            }
            // If nums[m] == target, we found the index
            else{
                return m;
            }
        }
        return -1;
    }
}
