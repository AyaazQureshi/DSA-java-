class Solution {
    public int maxDepth(String s) {
        Stack<Character> st = new Stack<>();
        int n = s.length();
        int c=0,mx=0;
        for(int i=0;i<n;i++){
            char ch  = s.charAt(i);
            if(ch=='(') {
                st.push(ch);
                c++;
                mx = Math.max(mx,c);
            }
            else if(st.size()>0 && ch==')'){
                st.pop(); 
                c--;
            }
        }
        return mx;
    }
}