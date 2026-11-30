class Solution {
    public int orangesRotting(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        boolean visit[][]=new boolean[m][n];
        Queue<int []>q=new LinkedList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==2){
                    q.add(new int[]{i,j});
                    visit[i][j]=true;
                }
            }}
            int step=0;
        int dir[][]={{1,0},{-1,0},{0,1},{0,-1}};
        while(!q.isEmpty()){
            int size=q.size();
            for(int i=0;i<size;i++){
                int arr[]=q.remove();
                int r=arr[0];
                int c=arr[1];
                for(int d[]:dir){
                    int nr=r+d[0];
                    int nc=c+d[1];
                    if(nr<0 || nc<0 || nr==m || nc==n || grid[nr][nc]==0 || visit[nr][nc]){
                        continue;
                    }
                    visit[nr][nc]=true;
                    grid[nr][nc]=2;
                    q.add(new int[]{nr,nc});
                }
            }
            step++;
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==1){
                    return -1;
                }
            }
        }
        return step-1<0?0:step-1;
    }
}