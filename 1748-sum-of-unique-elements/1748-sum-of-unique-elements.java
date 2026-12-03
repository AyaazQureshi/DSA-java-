class Solution {
    public int sumOfUnique(int[] nums) {
        int mx=-1;
        for(int ele:nums){
            mx  = Math.max(mx,ele);
        }
        int[] freq= new int[mx+1];
        for(int i=0;i<nums.length;i++){
            freq[nums[i]]++;
        }
        int sum=0;
       for(int i=0;i<freq.length;i++){
         if(freq[i]==1) sum+=i;
       }
       if(nums.length==1) return nums[0];
        return sum;
    }
}