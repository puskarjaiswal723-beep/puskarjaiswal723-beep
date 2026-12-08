class Solution {
    public int waysToSplitArray(int[] nums) {
        int n=nums.length;
        long prefix[]=new long[n+1];
        for(int i=1;i<=n;i++){
            prefix[i]=prefix[i-1]+nums[i-1];
        }
        int splits=0;
        for(int i=1;i<n;i++){
            long left=prefix[i];
            long right=prefix[n]-prefix[i];
            if(left>=right){
                splits++;
            }
        }
        return splits;
    }
}