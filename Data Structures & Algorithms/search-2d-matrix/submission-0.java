class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        
        int col = matrix[0].length ;
        int row = matrix.length;

        int top = 0;
        int bot = row - 1;

        while (top <= bot){
            int mid = (top + bot) /2; 
            if (target > matrix[mid][col - 1]){
                top = mid + 1;
            } else if (target < matrix[mid][0]){
                bot = mid - 1; 
            } else {
                break;
            }
        }

        if (!(top <= bot)){
            return false;
        }

        int mid = (top + bot) / 2;
        int l = 0;
        int r = col - 1;
        while (l <= r){
            int m = (l + r) / 2;
            if (target > matrix[mid][m]){
                l = m + 1;
            } else if (target < matrix[mid][m]){
                r = m -1;
            }else {
                return true;
            }
        }
        return false;
    }
}
