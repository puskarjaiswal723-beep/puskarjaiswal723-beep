class Solution {
    class Union{
        int par[];
        Union(int n){
            par=new int[n+1];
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
        boolean union(int x,int y){
            int px=find(x);
            int py=find(y);
            if(px==py){
                return true;
            }
            par[py]=px;
            return false;
        }
    }
    public int[] findRedundantDirectedConnection(int[][] edges) {
        int p[]=new int[edges.length+1];
        int first[]=null;
        int sec[]=null;
        for(int arr[]:edges){
            if(p[arr[1]]==0){
                p[arr[1]]=arr[0];
            }
            else{
                first=new int[]{p[arr[1]],arr[1]};
                sec=arr;
                break;
            }
        }
        Union un=new Union(edges.length);
        for(int arr[]:edges){
            if(sec!=null && sec[0]==arr[0] && sec[1]==arr[1]){
                continue;
            }
            if(un.union(arr[0],arr[1])){
                if(first!=null){
                    return first;
                }
                return arr;
            }
        }
        return sec;
    }
}