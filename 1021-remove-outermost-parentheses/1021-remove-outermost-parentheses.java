class Solution {
    public String removeOuterParentheses(String s) {
        int n = s.length();
        String ans="";
        Stack<Character> st = new Stack<>();
        for(int i=0;i<n;i++){
            char ch = s.charAt(i);
            if(st.size()==0){
                st.push(ch);
            }
            else if(st.size()!=0 && ch==')'){
                st.pop();
               if(st.size()>0){
                 ans+=ch;
                
               }
            }
            else{
                st.push(ch);
                ans+=ch;
            }
        }
        return ans;
    }
}
