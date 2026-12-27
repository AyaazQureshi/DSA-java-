class MyStack {
    Queue<Integer> q = new LinkedList<>();
    Queue<Integer> helper = new LinkedList<>();
    public MyStack() {
        
    }
    
    public void push(int x) {
        q.add(x);
    }
    
        // no extra q ke simple loop se
    public int pop() {
     // rear se udana h 
     int n = q.size();
     for(int i=1;i<=n-1;i++){
        q.add(q.remove());// q mei hi piche se add remove krke 
     }
     return q.remove();
    }
    
    public int top() {
         int n = q.size();
        for(int i=1;i<=n-1;i++){
        q.add(q.remove());// q mei hi piche se add remove krke 
     }
     int x =  q.peek();
     q.add(q.remove());
     return x;
    }



    // public int pop() {
    //   while(q.size()>1){
    //     helper.add(q.remove());
    //   }
    //   int x = q.remove();
    //   while(helper.size()>0){
    //     q.add(helper.remove());
    //   }
    //   return x;
    // }
    
    // public int top() {
    //     while(q.size()>1){
    //     helper.add(q.remove());
    //   }
    //   int x = q.peek();
    //   helper.add(q.remove());
    //   while(helper.size()>0){
    //     q.add(helper.remove());
    //   }
    //   return x;
    // }
    
    public boolean empty() {
        return (q.size()==0);
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */