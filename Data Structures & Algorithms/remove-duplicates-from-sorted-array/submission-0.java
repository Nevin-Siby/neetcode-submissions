class Solution {
    public int removeDuplicates(int[] nums) {

        int l=0;

        for(int i=0;i<nums.length;i++){
            if(nums[l] < nums[i]){
                l++;
                int temp = nums[i];
                nums[i] = nums[l];
                nums[l] = temp;
            }
        }

        return l+1;
        
    }
}