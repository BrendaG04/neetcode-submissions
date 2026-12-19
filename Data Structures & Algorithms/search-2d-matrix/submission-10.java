class Solution {

    public boolean searchMatrix(int[][] matrix, int target) {
        

        int rows = matrix.length;
        int cols = matrix[0].length;

        int top = 0;
        int bottom = rows - 1;
        while (top <= bottom){
            int mid = (top + bottom) / 2;
            if (target > matrix[mid][cols - 1] ){
                top = mid + 1;
            } else if (target < matrix[mid][0]){
                bottom = mid - 1;
            } else {
                break;
            }
        }

        if (!(top <= bottom)){
            return false;
        }

        int l = 0;
        int r = cols - 1;

        int mid = (top + bottom) / 2;

        while (l <= r){
            int m = l + (r - l) / 2;
            if (target > matrix[mid][m]){
                l = m + 1;
            } else if (target < matrix[mid][m]){
                r = m - 1;
            } else  {
                return true;
            }
        }
        return false;
    }
}
