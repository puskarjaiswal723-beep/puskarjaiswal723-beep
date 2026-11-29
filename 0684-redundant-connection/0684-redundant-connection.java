class Solution {
    class Union{
        int par[];
        int rank[];
        Union(int n){
            par=new int[n+1];
            rank=new int[n+1];
            for(int i=1;i<=n;i++){
                par[i]=i;
            }
        }
        int find(int x){
            if(par[x]!=x){
                par[x]=find(par[x]);
            }
            return par[x];
        }
        void union(int x,int y){
            int px=find(x);
            int py=find(y);
            if(px==py){
                return;
            }
            if(rank[px]<rank[py]){
                par[px]=py;
            }
            else if(rank[py]<rank[px]){
                par[py]=px;
            }
            else{
                par[py]=px;
                rank[px]++;
            }
        }
        boolean connected(int x,int y){
            return find(x)==find(y);
        }
    }
    public int[] findRedundantConnection(int[][] edges) {
        int x=-1;
        int y=-1;
        Union un=new Union(edges.length);
        for(int i=0;i<edges.length;i++){
            if(un.connected(edges[i][0],edges[i][1])){
                x=edges[i][0];
                y=edges[i][1];
            }
            else{
                un.union(edges[i][0],edges[i][1]);
            }
        }
    return new int[]{x,y};}
}