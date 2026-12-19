class Solution {
    public int[] dailyTemperatures(int[] arr) {
        int n = arr.length;
        Stack<Integer> st = new Stack<>();
        int[] nge = new int[n];

        for(int i=n-1;i>=0;i--){
             int c=0;
            while(st.size()>0 && arr[st.peek()]<=arr[i]) {
                st.pop();
            }
            if(st.size()==0) nge[i]=0;
            else nge[i]=st.peek() - i;
            st.push(i);
        }
        return nge;
    }
}
