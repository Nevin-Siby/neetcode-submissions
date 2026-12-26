class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> hm = new HashMap<>();

        for(int i=0;i<nums.length;i++){
            hm.put(nums[i], hm.getOrDefault(nums[i],0) + 1);
        }

        int[] arr = new int[k];
        int j =0;
        for(int i=0;i<k;i++){
            int maxKey = Integer.MIN_VALUE;
            int maxVal = 0;

            for(int entry: hm.keySet()){
                if(hm.get(entry) > maxVal){
                    maxKey = entry;
                    maxVal = hm.get(entry);
                }
            }
            
            arr[j] = maxKey;
            j++;
            hm.remove(maxKey);

        }
        return arr;
    }
}
