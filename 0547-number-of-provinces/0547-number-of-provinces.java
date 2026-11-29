class Solution {
    public int findCircleNum(int[][] grid) {
        int n=grid.length;
       boolean visit[]=new boolean[n];
       int count=0;
       for(int i=0;i<n;i++){
        if(visit[i]){
            continue;
        }
        Queue<Integer> q=new LinkedList<>();
        visit[i]=true;
        for(int j=0;j<n;j++){
            if(i==j){
                continue;
            }
            if(grid[i][j]==1){
                visit[j]=true;
                q.add(j);
            }
        }
        while(!q.isEmpty()){
            int r=q.poll();
            for(int j=0;j<n;j++){
                if(r==j){
                    continue;
                }
                if(grid[r][j]==1 && !visit[j]){
                    visit[j]=true;
                    q.add(j);
                }
            }
        }
        count++;
       }
    return count;}
}