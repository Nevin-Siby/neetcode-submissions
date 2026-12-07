class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        int a=0;
        HashSet<Integer> set = new HashSet<>();

        for(int b=0; b<nums.length;b++){
            if(b-a > k){
                set.remove(nums[a]);
                a++;
            }

            if(set.contains(nums[b])){
                return true;
            }

            set.add(nums[b]);
        }
        return false;
    }
}