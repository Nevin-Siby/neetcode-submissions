class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {

        for(int i=0;i<matrix.length;i++){

            if(matrix[i][0] <= target && matrix[i][matrix[i].length-1] >= target){
                return binarySearch(matrix[i], 0, matrix[i].length-1, target);
            } else{
                continue;
            }
        }
        return false;
        
    }

    public boolean binarySearch(int[] matrix, int l, int r, int x){

        while(l<=r){
            int mid= l+(r-l)/2;

            if(matrix[mid] == x){
                return true;
            } if(matrix[mid] > x){
                r = mid -1;
            } else{
                l = mid+1;
            }
        }

        return false;
    }
}
