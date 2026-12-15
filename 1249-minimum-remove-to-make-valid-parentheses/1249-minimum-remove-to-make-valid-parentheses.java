class Solution {
    public String minRemoveToMakeValid(String s) {
        int n = s.length();
        String ans = "";
        Stack<Character> st = new Stack<>();
        for(int i=0;i<n;i++){
            char ch = s.charAt(i);
            int ascii = (int)ch;
            if(ch=='(') {
                st.push(ch);
                ans+=ch;
            }
            else if(ascii>=97 && ascii<=122){
                ans+=ch;
            }
            else if(ch==')'){
                if(st.size()>0 && st.peek()=='(') {
                    st.pop();
                 ans+=ch;
                }
                else continue;
            }
        }


            // gpt for removing extr '('
         st.clear();
        String rev = "";

        for(int i = ans.length()-1; i >= 0; i--) {
            char ch = ans.charAt(i);

            if(ch == ')') {
                st.push(ch);
                rev += ch;
            }
            else if(ch == '(') {
                if(st.size() > 0) {
                    st.pop();
                    rev += ch;
                }
            }
            else {
                rev += ch;
            }
        }

        StringBuilder sb = new StringBuilder(rev);
        return sb.reverse().toString();
       
    }
}
// "lee(t(c)o)de"
// ""