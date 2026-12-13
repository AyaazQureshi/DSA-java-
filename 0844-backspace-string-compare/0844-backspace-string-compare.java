class Solution {
    public boolean backspaceCompare(String s, String t) {
        int n1 = s.length();
        int n2 = t.length();
        Stack<Character> st = new Stack<>();
        Stack<Character> gt = new Stack<>();
        for(int i=0;i<n1;i++){
            char ch = s.charAt(i);
            if(ch=='#'){
                if(st.size()>0) st.pop();
            }
            else  st.push(ch);
        }
        for(int i=0;i<n2;i++){
            char ch = t.charAt(i);
            
            if(ch=='#'){
                if(gt.size()>0) gt.pop();
            }
            else gt.push(ch);
        }
        String a="";String b="";
       while(st.size()>0){
        a+=st.peek();
         st.pop();
       }
       while(gt.size()>0){
        b+=gt.peek();
        gt.pop();
       }
       return (a.equals(b));
    }
}