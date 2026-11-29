class Solution {
    class Union{
        int par[];
        int rank[];
        Union(int n){
            par=new int[n];
            rank=new int[n];
            for(int i=0;i<n;i++){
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
       
    }
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        boolean arr[]=new boolean[requests.length];
        Union un=new Union(n);
        for(int i=0;i<requests.length;i++){
            int a=requests[i][0];
            int b=requests[i][1];
            int a1=un.find(a);
            int b1=un.find(b);
            boolean found=false;
            for(int j=0;j<restrictions.length;j++){
                int x=un.find(restrictions[j][0]);
                int y=un.find(restrictions[j][1]);
                if((x==a1 && b1==y) || (a1==y && b1==x)){
                    found=true;
                    break;
                }
            }
            if(!found){
                arr[i]=true;
                un.union(a,b);
            }
            
        }
    return arr;}
}