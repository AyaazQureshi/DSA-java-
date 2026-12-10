class Solution {
    public int[] canSeePersonsCount(int[] arr) {
        int n= arr.length;
        int[] ans= new int[n];
        Stack<Integer> st = new Stack<>();
        st.push(arr[n-1]);
        ans[n-1]=0;
        for(int i=n-2;i>=0;i--){
            // pop
            int c=0;
            while(st.size()>0 && st.peek()<=arr[i]){
                st.pop();
                c++;
            }
            if(st.size()!=0) c++; // agar khali nhi hua to bhi 1 add
            ans[i]=c;

            st.push(arr[i]);
        }
        return ans;
    }
}