class Solution {
    public int minimumBuckets(String hamsters) {
        int min=0;
        int n=hamsters.length();
        boolean visit[]=new boolean[n];
        int count=0;
        for(int i=0;i<n;i++){
            if(hamsters.charAt(i)=='H'){
                boolean prev=i==0?false:visit[i-1];
                boolean front=i==n-1?false:hamsters.charAt(i+1)=='.';
                if(prev){
                    continue;
                }
                else if(front){
                    visit[i+1]=true;
                    count++;
                }
                else if(i>0 && hamsters.charAt(i-1)=='.'){
                    visit[i-1]=true;
                    count++;
                }
                else{
                    return -1;
                }
            }
        }
    return count;}
}