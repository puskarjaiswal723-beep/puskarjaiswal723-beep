class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int arr[]:operations){
            int prev=arr[0];
            int curr=arr[1];
            if(map.containsKey(prev)){
                int idx=map.get(prev);
                nums[idx]=curr;
                map.put(nums[idx],idx);
            }
        }
        return nums;
    }
}