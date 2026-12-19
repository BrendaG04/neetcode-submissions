class Solution {
    public int missingNumber(int[] nums) {
        
        // O ( nlog n )
        // o (1)
        int n = nums.length;
        Arrays.sort(nums);

        for (int i = 0 ; i < n ; i++){
            if (nums[i] != i){
                return i;
            }
        }
        return n;

    }
}

