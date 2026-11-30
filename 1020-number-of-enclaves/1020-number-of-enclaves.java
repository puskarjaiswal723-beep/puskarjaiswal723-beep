class Solution {
    boolean visit[][];
    void dfs(int grid[][],int r,int c){
        if(r<0 || c<0 || r==grid.length || c==grid[0].length|| grid[r][c]==0||visit[r][c]){
            return;
        }
        visit[r][c]=true;
        grid[r][c]=0;
        dfs(grid,r+1,c);
        dfs(grid,r-1,c);
        dfs(grid,r,c+1);
        dfs(grid,r,c-1);
    }
    public int numEnclaves(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        visit=new boolean[m][n];
        for(int i=0;i<n;i++){
            if(grid[0][i]==1){
                dfs(grid,0,i);
            }
            if(grid[m-1][i]==1){
                dfs(grid,m-1,i);
            }
        }
        for(int i=0;i<m;i++){
            if(grid[i][0]==1){
                dfs(grid,i,0);
            }
            if(grid[i][n-1]==1){
                dfs(grid,i,n-1);
            }
        }
        int count=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==1){
                    count++;
                }
            }
        }
        return count;
    }
}