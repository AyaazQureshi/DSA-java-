class Solution {
    public int[] nextGreaterElement(int[] arr1, int[] arr2) {
        Stack<Integer> st = new Stack<>();
        int[] nge = new int[arr2.length];
        st.push(arr2[arr2.length-1]);
        nge[arr2.length-1]=-1;
        for(int i=arr2.length-2;i>=0;i--){
            //pop
            while(st.size()>0 && st.peek()<=arr2[i]) st.pop();
            //ans
             if(st.size()==0) nge[i]=-1;
             else nge[i]=st.peek();
            //push
            st.push(arr2[i]);
        }
        for(int i=0;i<arr1.length;i++){
            for(int j=0;j<arr2.length;j++){
                if(arr1[i]==arr2[j]){
                    arr1[i]=nge[j];
                    break;
                }
            }
        }
        return arr1;
    }
}