class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        if(grid[0][0]==1){
            return -1;
        }
        int n=grid.length;
        boolean visit[][]=new boolean[n][n];
        int dir[][]={{1,0},{-1,0},{0,1},{0,-1},{1,1},{-1,-1},{-1,1},{1,-1}};
        Queue<int[]> q=new LinkedList<>();
        q.add(new int[]{0,0});
        visit[0][0]=true;
        int stp=0;
        while(!q.isEmpty()){
            int size=q.size();
            for(int i=0;i<size;i++){
                int arr[]=q.remove();
                int r=arr[0];
                int c=arr[1];
                if(r==n-1 && c==n-1){
                    return stp+1;
                }
                for(int d[]:dir){
                    int nr=r+d[0];
                    int nc=c+d[1];
                    if(nr<0 || nc<0 || nr==n || nc==n ||visit[nr][nc] || grid[nr][nc]==1){
                        continue;
                    }
                    visit[nr][nc]=true;
                    //System.out.println(nr+"  "+nc);
                    q.add(new int[]{nr,nc});
                }
            }
            stp++;
        }
    return -1;}
}