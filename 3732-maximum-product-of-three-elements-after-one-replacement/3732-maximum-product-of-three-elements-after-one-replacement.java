class Solution {
    public long maxProduct(int[] nums) {
        int first=Math.abs(nums[0]);
        int sec=Math.abs(nums[1]);
        if(sec>first) {
            int temp=first;
            first=sec;
            sec=temp;
        }

        for(int i=2;i<nums.length;i++){
            int curr=Math.abs(nums[i]);
            if(curr>first){
                // System.out.println("*");
                sec=first;
                first=curr;
            }
            else if(curr>sec){
                sec=curr;
            }
        }
        return (long)Math.abs((long)first*sec*100000L);
    }
}