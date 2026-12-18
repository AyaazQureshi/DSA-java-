class Solution {
    public int priority(char ch){
        if(ch=='*' || ch=='/') return 2;
        else return 1;
    }
    public int solve(int val1,int val2,char ch){
        if(ch=='+') return val1+val2;
        else if(ch=='-') return val1-val2;
        else if(ch=='*') return val1*val2;
        else if(ch=='/') return val1/val2;
        return -1;
    }
    public int calculate(String s) {
       
        Stack<Integer> val = new Stack<>();
        Stack<Character> op = new Stack<>();
        int n=0;
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch==' ') continue;
            if(Character.isDigit(ch)){ //*
                n = n * 10 + (ch - '0');
                continue;
            }
            //if((int)ch>=48 && (int)ch<=57) val.push((int)ch-48); // ye hi kr wo jo * line h faltu h for handling extra digit bla bla
            else { // + - * /
                val.push(n); //*
                n = 0; //*
                if(op.size()==0) op.push(ch);
                else if(priority(op.peek())<priority(ch)) op.push(ch);
                else {
                    while(op.size()>0 && priority(op.peek())>=priority(ch)){ // work
                        int val2 = val.peek(); val.pop();
                        int val1 = val.peek(); val.pop();
                        char x = op.peek(); op.pop();
                        int ans = solve(val1,val2,x);
                        val.push(ans);
                    }
                    op.push(ch);
                }
            }
        }
           val.push(n);//*
        while(op.size()>0){
            int val2 = val.peek(); val.pop();
            int val1 = val.peek(); val.pop();
            char x = op.peek(); op.pop();
            int ans = solve(val1,val2,x);
            val.push(ans);
        }
        return val.peek();
    }   
}