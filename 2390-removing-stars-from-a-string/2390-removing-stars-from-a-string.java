class Solution {
    public String removeStars(String s) {
        int n = s.length();
         String ans="";
        Stack<Character> st = new Stack<>();
         Stack<Character> gt = new Stack<>();
        for(int i=0;i<n;i++){
            char ch = s.charAt(i);
            if(ch=='*') st.pop();
            else st.push(ch);
        }
        while(st.size()>0){
            gt.push(st.peek());
            if(gt.size()>0) st.pop();
        }
         while(gt.size()>0){
            ans+=gt.peek();
            gt.pop();
        }
        return ans;
    }
}