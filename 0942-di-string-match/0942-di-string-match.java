class Solution {
    public int[] diStringMatch(String s) {
        int[] ans = new int[s.length()+1];
        int a=0,b=s.length();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch=='I') {
                ans[i]=a; 
                a++;
            }
            else{
                ans[i]=b;
                b--;
            }
        }
        if(s.charAt(s.length()-1)=='D') ans[s.length()]=a;
        else ans[s.length()]=b;
        return ans;
    }
}