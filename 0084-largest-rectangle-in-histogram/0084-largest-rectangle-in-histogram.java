class Solution {
    public int largestRectangleArea(int[] arr) {
        int n = arr.length;
        int[] nsi = new int[n];
        Stack<Integer> st = new Stack<>();
        nsi[n-1] = n;
        st.push(n-1);
        for(int i=n-2;i>=0;i--){
            while(st.size()>0 && arr[st.peek()]>=arr[i]) st.pop();
            if(st.size()==0) nsi[i] = n;
            else nsi[i] = st.peek();
            st.push(i);
        }

        int[] psi = new int[n];
        Stack<Integer> gt = new Stack<>();
         psi[0] = -1;
        gt.push(0);
        for(int i=1;i<n;i++){
            while(gt.size()>0 && arr[gt.peek()]>=arr[i]) gt.pop();
            if(gt.size()==0) psi[i] = -1;
            else psi[i] = gt.peek();
            gt.push(i);
        }

        int maxArea=0;
        for(int i=0;i<n;i++){
            int area = arr[i]* (nsi[i]-psi[i]-1);  // height * width
            maxArea = Math.max(area,maxArea);
        }
        return maxArea;
    }
}