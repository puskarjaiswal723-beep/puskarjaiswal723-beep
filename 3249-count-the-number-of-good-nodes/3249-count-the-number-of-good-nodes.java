class Solution {
    int count=0;
    boolean visit[];
    int dfs(List<Integer> graph[],int src,int par){
        if(graph[src].size()==0){
            count++;
            return 1;
        }
        boolean can=true;
        int first=-1;
        int curr=0;
        for(int i=0;i<graph[src].size();i++){
            int n=graph[src].get(i);
            if(n==par){
                continue;
            }
            int neigh=dfs(graph,n,src);
            // System.out.println(neigh);
            curr+=neigh;
            if(first==-1){
                first=neigh;
            }
           else if(first!=neigh){
                can=false;
           }
        }
        if(can){
            count++;
        }
        return curr+1;
    }
    public int countGoodNodes(int[][] edges) {
        int n=edges.length;
        visit=new boolean[n+1];
        List<Integer> graph[]=new ArrayList[n+1];
        for(int i=0;i<=n;i++){
            graph[i]=new ArrayList<>();
        }
        //System.out.println(graph.length);
        for(int arr[]:edges){
            graph[arr[0]].add(arr[1]);
            graph[arr[1]].add(arr[0]);
        }
        dfs(graph,0,-1);
        return count;
    }
}