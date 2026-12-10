class Solution {
    public boolean validPalindrome(String s) {
        
        int l=0;
        int r = s.length() -1;
        char[] arr = s.toCharArray();

        while(l<r){
            if(arr[l] != arr[r]){
                return isPalindrome(arr, l+1, r) || isPalindrome(arr, l, r-1);
            }
            l++;
            r--;
        }

        return true;
    }

    public boolean isPalindrome(char[] arr, int l, int r){

        while(l<r){
            if(arr[l] != arr[r]){
                return false;
            }
            l++;
            r--;
        }

        return true;
    }
}