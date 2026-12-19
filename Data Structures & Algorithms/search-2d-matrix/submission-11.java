class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        
        int ROWS = matrix.length;
        int COLS = matrix[0].length;

        int top = 0 ;
        int bottom = ROWS - 1;

        while (top <= bottom){
            int mid = (top + bottom) / 2;
            if (target > matrix[mid][COLS - 1]) {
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

        int l = 0 ;
        int r = matrix[0].length  - 1; 
        int mid = (top + bottom) / 2;
        while (l <= r ){
            int m = (l + r) / 2;
            if (target > matrix[mid][m]){
                l = m + 1;
            } else if (target < matrix[mid][m]){
                r = m - 1;
            } else {
                return true;
            }
        }
        return false;
    }
}
