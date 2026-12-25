class Solution {
    public int largestAltitude(int[] gain) {
        int ans=0;int x=0;
        for(int i=0;i<gain.length;i++){
           int altitude = gain[i]+x;
            x = altitude;
            ans = Math.max(ans,x);
        }
        return ans;
    }
}

// alt=-5 x=-5 ans=0;
// -4 ans=