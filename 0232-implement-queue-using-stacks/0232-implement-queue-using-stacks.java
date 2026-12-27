class MyQueue {
     Stack<Integer> st = new Stack<>();
    public MyQueue() {
        
    }
    
    public void push(int val) {
        st.push(val);
    }
    
    public int pop() {
        Stack<Integer> helper = new Stack<>();
        while(st.size()>0){
            helper.push(st.peek());
            st.pop();
        }
         int x = helper.pop();
         while(helper.size()>0){
            st.push(helper.peek());
            helper.pop();
        }
        return x;
    }
    
    public int peek() {
         Stack<Integer> helper = new Stack<>();
        while(st.size()>0){
            helper.push(st.peek());
            st.pop();
        }
         int x = helper.peek();
         while(helper.size()>0){
            st.push(helper.peek());
            helper.pop();
        }
        return x;
    }
    
    public boolean empty() {
        return (st.size()==0);
    }
}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */