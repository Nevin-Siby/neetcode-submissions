class Solution {
    public boolean isIsomorphic(String s, String t) {

        Map<Character, Character> map1 = new HashMap<>();
        Map<Character, Character> map2 = new HashMap<>();

        if(s.length() != t.length()){
            return false;
        }

        for(int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            char r = t.charAt(i);

            if(map1.containsKey(c)) {
                if(map1.get(c) != r) {
                    return false;
                }
            } else {
                map1.put(c, r);
            }

            if(map2.containsKey(r)) {
                if(map2.get(r) != c) {
                    return false;
                }
            } else {
                map2.put(r, c);
            }
        }

        return true;
    

    }
}