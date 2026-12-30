class Solution {

    public String encode(List<String> strs) {
        StringBuilder sc = new StringBuilder();
        for(String st : strs){
            int len = st.length();
            sc.append(len);
            sc.append('#');
            sc.append(st);
        }
        return sc.toString();
    }

    public List<String> decode(String str) {

        ArrayList<String> strs = new ArrayList<>();
        int l = 0;

        while(l<str.length()){
            int r = l;

            while(str.charAt(r) != '#'){
                r++;
            }

            int len = Integer.parseInt(str.substring(l,r));
            String st = str.substring(r+1, r+1+len);
            strs.add(st);
            l = r+1+len;
        }

        return strs;

    }
}
