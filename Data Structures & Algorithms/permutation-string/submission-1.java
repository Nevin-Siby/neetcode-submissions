class Solution {
    public boolean checkInclusion(String s1, String s2) {
        
         if(s1.length() > s2.length()) return false;

        int[] freq1 = new int[26];
        int[] freq2 = new int[26];

        for(int i = 0; i < s1.length(); i++) {
            freq1[s1.charAt(i) - 'a']++;
            freq2[s2.charAt(i) - 'a']++;
        }

        int l = 0;
        int r = s1.length();

        while(true) {

            int len = 0;

            for(int i = 0; i < 26; i++) {
                if(freq1[i] == freq2[i]) {
                    len++;
                }
            }

            if(len == 26) return true;

            if(r == s2.length()) break;

            freq2[s2.charAt(l) - 'a']--;
            freq2[s2.charAt(r) - 'a']++;

            l++;
            r++;
        }

        return false;
    }
}
