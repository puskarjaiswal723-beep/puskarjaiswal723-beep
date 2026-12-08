class Solution {
    public int findMaxForm(String[] strs, int m, int n) {
        int dp[][]=new int[m+1][n+1];
        for(int i=0;i<strs.length;i++){
            int o=0;
            int z=0;
            for(char ch:strs[i].toCharArray()){
                if(ch=='0'){
                    z++;
                }
                else{
                    o++;
                }
            }
            for(int l=m;l>=z;l--){
                for(int r=n;r>=o;r--){
                    dp[l][r]=Math.max(dp[l][r],1+dp[l-z][r-o]);
                }
            }
        }
        return dp[m][n];
    }
}