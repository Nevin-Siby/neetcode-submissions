class Solution {
    public int search(int[] nums, int target) {

        return binary(nums, 0, nums.length-1, target);
    }

    public int binary(int[] nums, int l, int r, int x){

        if(l<=r){
            int mid = l + (r-l)/2;

            if(nums[mid] == x){
                return mid;
            } else if(nums[mid] > x){
                return binary(nums, l , mid -1, x);
            } else{
                return binary(nums, mid + 1, r, x);
            }
        }

        return -1;
    }
}
