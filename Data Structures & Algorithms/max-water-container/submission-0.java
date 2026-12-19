class Solution {
    public int maxArea(int[] heights) {
        
        int l = 0 ;
        int r = heights.length - 1;
        int maxProd = 0;
        int currProd = 0;


        while (l < r){
            int width = r - l;
            int height = Math.min(heights[l], heights[r]);
            currProd = height * width;
            maxProd = Math.max(maxProd, currProd);

            if (heights[l] < heights[r]) {
                l++;
            } else {
                r--;
            }
        }
        return maxProd;
    }
}
