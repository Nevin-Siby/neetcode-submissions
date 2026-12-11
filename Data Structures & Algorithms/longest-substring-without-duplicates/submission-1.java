class Solution {
    public int lengthOfLongestSubstring(String s) {
        if (s == null || s.isEmpty()) return 0;

        int l=0;
        int m=0;
        HashSet<Character> hs = new HashSet<>();

        for(int i=0;i<s.length();i++){

            while(hs.contains(s.charAt(i))){
                hs.remove(s.charAt(l));
                l++;
            }

            hs.add(s.charAt(i));
            m = Integer.max(m, hs.size());
        }

        return m;
        
    }
}
