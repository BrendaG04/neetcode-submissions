class Solution {
    public int maxArea(int[] heights) {
        

        int currMax = 0;
        int globalMax = 0;
        int l = 0;
        int r = heights.length - 1;
        while (l < r){
            int height = Math.min(heights[l], heights[r]);
            int width = r - l;
            currMax = height * width;
            globalMax = Math.max(currMax, globalMax);

            if (heights[l] < heights[r]){
                l++;
            }else {
                r--;
            }
        }
        return globalMax;
    }
}
