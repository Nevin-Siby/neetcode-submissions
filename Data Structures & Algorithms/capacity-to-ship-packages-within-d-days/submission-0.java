class Solution {
    public int shipWithinDays(int[] weights, int days) {
        
        int maxLoad = 0;
        int weightsSum =0;
        for(int i=0; i<weights.length;i++){
            weightsSum += weights[i];
            maxLoad = Math.max(maxLoad, weights[i]);
        }

        int low = maxLoad;
        int high = weightsSum;

        while(low<=high){
            int mid = low + (high-low)/2;

            int reqDays = daysNeeded(weights, mid);

            if(reqDays > days){
                low = mid+1;
            } else{
                high = mid -1;
            }
        }
        return low;
    }

    public int daysNeeded(int[] weights, int capacity){

        int days = 1;
        int loads = 0;
        
        for(int i=0; i<weights.length;i++){
            if(weights[i] + loads > capacity){
                days++;
                loads = weights[i];
            } else{
                loads += weights[i];
            }
        }
        return days;
    }
}