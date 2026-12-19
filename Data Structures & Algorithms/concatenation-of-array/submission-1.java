class Solution {
    public int[] getConcatenation(int[] nums) {
        int n = nums.length * 2;          // Step 1: total length of ans = double nums
        int[] ans = new int[n];           // Step 2: create new array of size n
        int index = 0;                    // Step 3: keep track of where to insert

        for (int i = 0; i < 2; i++) {     // Step 4: repeat twice (once for each copy of nums)
            for (int num : nums) {       // Step 5: loop through each number in nums
                ans[index] = num;        // Step 6: insert number into ans at current index
                index++;                 // Step 7: move index forward
            }
        }

        return ans;
    }
}