class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long prefix[]=new long[n+1];
        for(int i=1;i<=n;i++){
            prefix[i]=prefix[i-1]+(long)nums[i-1];
        }
        if(prefix[n]==0){
            return 0;
        }
        int idx=0;
        long min=Integer.MAX_VALUE;
        for(int i=n;i>0;i--){
            long left=prefix[i];
            long right=prefix[n]-prefix[i];
            //System.out.println(left+" "+right);
            long r=n-i==0?1:n-i;
            long curr=Math.abs(right/r-(long)left/i);
            if(curr<=min){
                min=curr;
                idx=i-1;
                 //System.out.println("curr "+curr);
            }
        }
    return idx;}
}