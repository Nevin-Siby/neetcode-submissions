class Solution {
    public boolean isPalindrome(String s) {

        s = s.replaceAll("[^a-zA-Z0-9]", "");
        s = s.toLowerCase();
        int f = 0;
        int l = s.length() - 1;

        while(f<l){
            if(s.charAt(f)  != s.charAt(l)){
                return false;
            }
            f++;
            l--;
        }

        return true;
        
    }
}
