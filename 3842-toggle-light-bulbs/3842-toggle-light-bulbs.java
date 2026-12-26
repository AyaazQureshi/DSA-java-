class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> arr) {
        List<Integer> ans = new ArrayList<>();
        int mx=-1;
        for(int i=0;i<arr.size();i++){
            mx = Math.max(mx,arr.get(i));
        }
        int[] freq = new int[mx+1];
        for(int i=0;i<arr.size();i++){
            //int indx = freq[arr.get(i)];
            if(freq[arr.get(i)]==0) freq[arr.get(i)]=1;
            else  freq[arr.get(i)]=0;
        }
        for(int i=0;i<freq.length;i++){
            if(freq[i]==1) ans.add(i);
        }
        return ans;
    }
}