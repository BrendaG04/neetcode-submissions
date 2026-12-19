class Solution {
    public int missingNumber(int[] nums) {
        
        //O(n)
        //O(1)
        int n = nums.length;

        int ans =  0;
        for (int i = 0 ; i <= n ; i++){
            ans = ans ^ i;
        }

        for (int i = 0 ; i < nums.length ; i++){
            ans  = ans ^ nums[i];
        }
        return ans ; 
    }
}
