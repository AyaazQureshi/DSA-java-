class Solution {
    public String clearDigits(String s) {
        String ans = "";
        Stack<Character> st = new Stack<>();
        Stack<Character> helper = new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if((int)ch>=97 && (int)ch<=122){
                st.push(ch);
            }
            else st.pop();
        }
        while(st.size()>0){
            helper.push(st.peek());
            st.pop();
        }
        while(helper.size()>0){
            ans+=helper.peek();
            helper.pop();
        }
        return ans;
    }
}