class Solution {
    public int removeElement(int[] nums, int val) {

        int a = 0;
        int b = nums.length-1;
        int c = 0;

        while(a<=b){
            if(nums[a] != val){
                a++;
                c++;
            } else{
                int temp = nums[a];
                nums[a] = nums[b];
                nums[b] = temp;
                b--;
            }

        }

        return c;
        
    }
}