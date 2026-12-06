class Solution {
    public int calPoints(String[] operations) {

        Stack<Integer> st = new Stack<>();
        int score = 0;
        for(int i=0;i<operations.length;i++){

            if(operations[i].equals("+")){
                int first = st.peek();
                int second = st.get(st.size() - 2);
                score = first + second;
                st.push(score);
            } else if(operations[i].equals("D")){
                int first = st.peek();
                score = 2*first;
                st.push(score);
            } else if(operations[i].equals("C")){
                st.pop();
            } else{
                int num = Integer.parseInt(operations[i]);
                st.push(num);
            }
        }

        int total = 0;
        for(int n: st){
            total += n;
        }

        return total;
        
    }
}