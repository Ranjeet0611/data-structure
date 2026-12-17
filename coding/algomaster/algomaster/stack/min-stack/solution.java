class MinStack {
    Stack<Integer> st;
    Stack<Integer> minSt;
    public MinStack() {
        st = new Stack<>();
        minSt = new Stack<>();
    }
    public void push(int val) {
        if(!minSt.isEmpty()){
            if(minSt.peek()>=val){
                minSt.push(val);
            }
        }
        else{
            minSt.push(val);
        }
        st.push(val);
    }
    public void pop() {
        if(st.isEmpty()){
            return;
        }
        int top = st.peek();
        if(top==minSt.peek()){
             minSt.pop();
          }
          st.pop();
    }
    public int top() {
        return st.peek();
    }

    public int getMin() {
        return minSt.peek();
    }
}