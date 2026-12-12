class MinStack {
    Stack<Integer> st;
    Stack<Integer> temp;
    
    public MinStack() {
          st = new Stack<>();
          temp = new Stack<>();
    }
    
    public void push(int val) {
        st.push(val);
        if(temp.size()==0 || val<temp.peek()){
            temp.push(val);
        }
        else{
             temp.push(temp.peek());
        }
    }
    
    public void pop() {
        st.pop();
        temp.pop();
    }
    
    public int top() {
      return  st.peek();
    
    }
    
    public int getMin() {
        // // lets try O(n)
        // int min = Integer.MAX_VALUE;
        // while(st.size()>0){
        //     if(st.peek()<min){
        //         min = st.peek();
        //     }
        //     temp.push(st.peek());
        //     st.pop();
        // }
        // while(temp.size()>0){
        //     st.push(temp.peek());
        //     temp.pop();
        // }
        // return min;
        // now O(1)
        return temp.peek();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */