class Solution {
    public boolean isIsomorphic(String s, String t) {

        Map<Character, Character> map1 = new HashMap<>();
        Map<Character, Character> map2 = new HashMap<>();

        if(s.length() != t.length()){
            return false;
        }

        for(char c: s.toCharArray()){
            map.add(c, getOrDefault(c,0) + 1);
        }

        for(char r: t){
            map.add(r, getOrDefault(r,0) + 1);
        }

        for(int i =0;i<=s.lenght();i++){
            char c = s.charAt(i);
            char r = t.charAt(i);
            char a = map1.get(c)
            char a = map1.get(r)
        }
        return true;
        
    }
}