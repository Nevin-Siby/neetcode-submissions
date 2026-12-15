class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {

        int rl = matrix.length;
        int cl = matrix[0].length;

        int l=0;
        int r = (rl*cl) -1;
        
        while(l<=r){
            int mid = l+(r-l)/2;
            int row = mid/cl;
            int col = mid%cl;

            if(matrix[row][col] == target){
                return true;
            } else if(matrix[row][col] > target){
                r = mid -1;
            } else{
                l = mid + 1;
            }
        }

        return false;
        
    }
}
