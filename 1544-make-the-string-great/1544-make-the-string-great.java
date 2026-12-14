class Solution {
    public String makeGood(String s) {
        int n = s.length();
        String ans="";
        Stack<Character> st = new Stack<>();
         Stack<Character> gt = new Stack<>();
        for(int i=0;i<n;i++){
            char ch  = s.charAt(i);
            int ascii = (int)(ch);
            if(ascii>=65 && ascii<=90){
                if(st.size()>0 && st.peek()==(int)ch+32) st.pop();
                 else{
                st.push(ch);
            }
            } 
            
             else if(ascii>=97 && ascii<=122){
                if(st.size()>0 && st.peek()==(int)ch-32) st.pop();
                 else{
                st.push(ch);
            }
            }
           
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