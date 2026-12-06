class Solution {
    public int maxNumberOfBalloons(String text) {

        int[] alpha = new int[26];
        int[] beta = new int[26];
        String b = "balloon";

        for(char c: b.toCharArray()){
            alpha[c - 'a']++;
        }
        
        for(char z : text.toCharArray()){
            beta[z - 'a']++;
        }
        int result = Integer.MAX_VALUE;

        for(int i = 0; i < 26; i++){
            if(alpha[i] > 0){
                result = Math.min(result, beta[i] / alpha[i]);
            }
        }

        return result;
       
    }
}