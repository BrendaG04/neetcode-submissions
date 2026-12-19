class Solution {
    public int[] getConcatenation(int[] nums) {
        int n = nums.length * 2;
        int [] res = new int [n];
        int index = 0;

        for (int i = 0 ; i < 2 ; i++){
            for (int num : nums){
                res[index++] = num;
            }
        }
        return res;
    }
}