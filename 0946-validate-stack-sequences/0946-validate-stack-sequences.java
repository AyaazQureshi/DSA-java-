class Solution {
    public boolean validateStackSequences(int[] pushed, int[] popped) {
        Stack<Integer> st = new Stack<>();
        int n = pushed.length;
        int x=0;
        for(int i=0;i<n;i++){
            st.push(pushed[i]);
            while(st.size() > 0 && x<popped.length && popped[x]==st.peek()){
                 st.pop();
                 x++;
            }
        }
        
        if(st.size()==0) return true;
        return false;
    }
}