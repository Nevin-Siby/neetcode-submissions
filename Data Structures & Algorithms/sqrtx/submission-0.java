class Solution {
    public int mySqrt(int x) {

        int l=0;
        int r = x;

        while(l<=r){

            long mid= l+ (r-l)/2;

            if(mid * mid ==x){
                return (int) Math.floor(mid);
            } else if(mid * mid > x){
                r = (int) mid-1;
            } else{
                l = (int) mid + 1;
            }
        }

        return (int) Math.floor(r);

        
    }
}