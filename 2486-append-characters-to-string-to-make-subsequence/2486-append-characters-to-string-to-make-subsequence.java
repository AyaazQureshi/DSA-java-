class Solution {
    public int appendCharacters(String s, String t) {
        int i=0,j=0;
        int ans=0;
        while(i<s.length() && j<t.length()){
            char ch = s.charAt(i);
            char dh = t.charAt(j);
            if(ch==dh){
                i++; j++;
            }
            else {
                ans = t.length()-j;
                break;
            }
        }
        return ans;
    }
}