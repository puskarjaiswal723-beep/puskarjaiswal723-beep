class Solution {
    boolean visit[][];
        Queue<int[]> q=new LinkedList<>();
        int count=0;
    void dfs(int grid[][],int r,int c){
        if(r<0 || c<0 || r==grid.length || c==grid[0].length || visit[r][c] || grid[r][c]==0){
            return;
        }
        q.add(new int[]{r,c});
        //System.out.println(count+": "+r+" "+c);
        count++;
        grid[r][c]=-1;
        visit[r][c]=true;
        dfs(grid,r+1,c);
        dfs(grid,r-1,c);
        dfs(grid,r,c+1);
        dfs(grid,r,c-1);
    }
    int bfs(int grid[][]){
        int r=grid.length;
        int c=grid[0].length;
        boolean vis[][]=new boolean[r][c];
        int dir[][]={{1,0},{-1,0},{0,1},{0,-1}};
        int stp=0;
        while(!q.isEmpty()){
            int size=q.size();
            for(int i=0;i<size;i++){
                int arr[]=q.remove();
                 //System.out.println(Arrays.toString(arr));
                int r1=arr[0];
                int c1=arr[1];
                if(grid[r1][c1]==1){
                    return stp-1;
                }
                for(int d[]:dir){
                    int nr=r1+d[0];
                    int nc=c1+d[1];
                    if(nr<0 || nc<0 || nr==r || nc==c|| visit[nr][nc]){
                       continue;
                    }
                    if(!vis[nr][nc]){
                        q.add(new int[]{nr,nc});
                        vis[nr][nc]=true;
                    }
                }

            }
            stp++;
        }
    return stp;}
    public int shortestBridge(int[][] grid) {
        int r=grid.length;
        int c=grid[0].length;
        visit=new boolean[r][c];
        for(int i=0;i<r;i++){
            boolean found=false;
            for(int j=0;j<c;j++){
                if(grid[i][j]==1){
                    dfs(grid,i,j);
                    found=true;
                    break;
                }
            }
            if(found){
                break;
            }
        }
        
       return bfs(grid);  }
}