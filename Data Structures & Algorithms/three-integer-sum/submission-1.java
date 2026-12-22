class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        int n = nums.length;
        ArrayList<List<Integer>> sol = new ArrayList();
        Arrays.sort(nums);
        for(int i=0;i<n-2;i++){
            if(i>0 && nums[i] == nums[i-1]){
                continue;
            }
            int l=i+1;
            int r = n-1;
            while(l<r){
                int s = nums[l] + nums[r];
                
                if(s + nums[i] == 0){
                    ArrayList<Integer> arr = new ArrayList();
                    arr.add(nums[i]);
                    arr.add(nums[l]);
                    arr.add(nums[r]);
                    sol.add(arr);
                    l++;
                    r--;
                    while(l < r && nums[l] == nums[l-1]){
                        l++;
                    }

                    while(l < r && nums[r] == nums[r+1]){
                        r--;
                    }
                } else if(s+nums[i] > 0){
                    r--;
                } else{
                    l++;
                }
            }
        }
        return sol;
    }
}
