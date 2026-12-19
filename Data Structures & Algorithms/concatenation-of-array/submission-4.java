class Solution {
    public int[] getConcatenation(int[] nums) {
        
        int n = nums.length * 2;
        int [] ans = new int [n];
        int j = 0;
        for (int i = 0 ; i < 2 ; i++){
            for (int num : nums){
                ans[j++] = num;
            }
        }
        return ans;
    }
}