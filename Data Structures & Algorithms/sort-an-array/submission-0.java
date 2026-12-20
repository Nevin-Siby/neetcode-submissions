class Solution {
    public int[] sortArray(int[] nums) {

        mergeSort(nums, 0, nums.length-1);
        return nums;
        
    }

    public void mergeSort(int[] nums, int l, int r){

        if(l>=r) return;
        int mid = l + (r-l)/2;

        mergeSort(nums, l , mid);
        mergeSort(nums, mid+1 , r);

        merge(nums, l, mid, r);
    }

    public void merge(int[] nums, int l, int mid, int r){

        int left = l;
        int right = mid+1;
        ArrayList<Integer> temp = new ArrayList<>();

        while(left<=mid && right<=r){

            if(nums[left] <= nums[right]){
                temp.add(nums[left]);
                left++;
            } else{
                temp.add(nums[right]);
                right++;
            }
        }

        while(left<=mid){
            temp.add(nums[left]);
            left++;
        }

        while(right <= r){
            temp.add(nums[right]);
            right++;
        }

        for(int i = 0; i < temp.size(); i++){
            nums[l + i] = temp.get(i);
        }
    }
}
