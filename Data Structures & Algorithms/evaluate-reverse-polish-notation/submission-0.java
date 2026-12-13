class Solution {
    public int evalRPN(String[] tokens) {

        int t=0;
        Stack<Integer> st = new Stack<>();

        while(t<tokens.length){

            int s = 0;
            int a = 0;
            int b=0;
            if(tokens[t].equals("+")){
                a = st.pop() ;
                b =  st.pop();
                s = a + b;
                st.push(s);
                t++;
            } else if(tokens[t].equals("-")){
                a = st.pop() ;
                b =  st.pop();
                s = b-a;
                st.push(s);
                t++;
            } else if(tokens[t].equals("*")){
                a = st.pop() ;
                b =  st.pop();
                s = a*b;
                st.push(s);
                t++;
            } else if(tokens[t].equals("/")){
                a = st.pop() ;
                b =  st.pop();
                s = b/a;
                st.push(s);
                t++;
            } else{
                st.push(Integer.parseInt(tokens[t]));
                t++;
            }
        }
        
        return st.peek();
    }
}
