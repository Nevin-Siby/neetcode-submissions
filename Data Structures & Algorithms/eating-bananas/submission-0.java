class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        int min = 1;
        int max = 0;

        for(int i=0;i<piles.length;i++){
            max = Math.max(max, piles[i]);
        }
        int minRate=(max);
        
        while(min<=max){
            int mid = min + (max-min)/2;
            int hours =0;
            long total_hours =0;
            for(int banana: piles){
                hours = banana/mid;
                if(banana%mid !=0){
                    hours++;
                }
                total_hours = total_hours+hours;
            }

            if(total_hours<=h){
                minRate = Math.min(minRate, mid);
                max = mid-1;
            } else{
                min = mid+1;
            }
        }

        return minRate;
    }
}
