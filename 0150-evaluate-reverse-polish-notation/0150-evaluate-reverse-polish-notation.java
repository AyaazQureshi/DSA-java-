class Solution {
    public int solve(int val1,int val2,String ch){
        if(ch.equals("+")) return val1+val2;
        if(ch.equals("-")) return val1-val2;
        if(ch.equals("*")) return val1*val2;
        if(ch.equals("/")) return val1/val2;
        return -1;
    }
    public int evalRPN(String[] s) {
        Stack<Integer> val = new Stack<>();
        for(int i=0;i<s.length;i++){
            String ch = s[i];
            if(!ch.equals("+") && !ch.equals("-") &&
               !ch.equals("*") && !ch.equals("/")) 
                val.push(Integer.parseInt(ch));
            else{
                int val2 = val.peek();val.pop();
                int val1 = val.peek();val.pop();
                int ans = solve(val1,val2,ch);
                val.push(ans);
            }
        }
        return val.peek();
    }
}