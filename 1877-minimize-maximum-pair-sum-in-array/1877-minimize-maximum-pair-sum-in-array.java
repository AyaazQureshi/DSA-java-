class Solution {
    public int minPairSum(int[] arr) {
        Arrays.sort(arr);
        int n = arr.length;
        int i=0,j=n-1;
        int mx=0;
        while(i<=j){
             int sum = arr[i]+arr[j];
              mx = Math.max(mx,sum);
             i++;j--;
        }
       return mx;
    }
}
//234456