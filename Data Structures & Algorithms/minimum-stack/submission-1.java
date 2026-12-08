class MinStack {

    Stack<Integer> st = new Stack<>();
    Stack<Integer> stm = new Stack<>();

    public MinStack() {
        
    }
    
    public void push(int val) {
        st.push(val);
        if(stm.isEmpty() || val <= stm.peek()){
            stm.push(val);
        }
    }
    
    public void pop() {
        if(st.peek().equals(stm.peek())){
            stm.pop();
        }
        st.pop();
    }
    
    public int top() {
        return st.peek();
    }
    
    public int getMin() {
        return stm.peek();
    }
}
