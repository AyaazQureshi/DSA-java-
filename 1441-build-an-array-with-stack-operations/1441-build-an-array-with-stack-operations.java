class Solution {
    public List<String> buildArray(int[] target, int n) {
        List<String> ans = new ArrayList<>();
       int x=1;int i=0;
        
        while(i<target.length){
            if(target[i]==x){
                 ans.add("Push");
                 x++;i++;
            }
            else {
                ans.add("Push");
                ans.add("Pop");
                x++;
            }
        }
        return ans;
    }
}
//x=2 