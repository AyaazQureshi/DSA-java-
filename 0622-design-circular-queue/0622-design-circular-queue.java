class MyCircularQueue {
    int f;
    int b;
    int s;// curr size
    int c; // capacity
    ArrayList<Integer> arr;
    public MyCircularQueue(int k) { // k mtlb capacity
        f=0;b=0;s=0;
        c=k;
        arr = new ArrayList<>(k);
        for(int i = 0; i < k; i++) {
                arr.add(0);
           }
    }
    
    public boolean enQueue(int val) { //push
        if(s==c) return false;
       arr.set(b, val);
        b++;
        if(b==c) b=0;
        s++;
        return true;
    }
    
    public boolean deQueue() { // pop
        if(s==0) return false;
        f++;
        if(f==c) f=0;
        s--;
        return true;
    }
    
    public int Front() {
        if(s==0) return -1;
        return arr.get(f); 
    }
    
    public int Rear() {
         if(s==0) return -1;
          if(b==0) return arr.get(c-1);
          return arr.get(b-1); 
    }
    
    public boolean isEmpty() {
        if(s==0) return true;
        return false;
    }
    
    public boolean isFull() {
        if(s==c) return true;
        return false;
    }
}

/**
 * Your MyCircularQueue object will be instantiated and called as such:
 * MyCircularQueue obj = new MyCircularQueue(k);
 * boolean param_1 = obj.enQueue(value);
 * boolean param_2 = obj.deQueue();
 * int param_3 = obj.Front();
 * int param_4 = obj.Rear();
 * boolean param_5 = obj.isEmpty();
 * boolean param_6 = obj.isFull();
 */