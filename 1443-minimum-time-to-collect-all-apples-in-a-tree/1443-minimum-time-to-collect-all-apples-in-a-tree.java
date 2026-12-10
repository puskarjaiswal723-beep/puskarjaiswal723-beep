class Solution {
    class Edge{
        int src;
        int dst;
        Edge(int src,int dst){
            this.src=src;
            this.dst=dst;
        }
    }
    boolean visit[];
   int dfs(List<Edge> graph[],int src,int par,List<Boolean> can){
        int total=0;
        boolean y=false;
        if(can.get(src)){
            y=true;
        }
        for(Edge e:graph[src]){
            if(e.dst==par){
                continue;
            }
            total+=dfs(graph,e.dst,src,can);
            if(total>0){
                y=true;
            }
        }
        return total+=(y?2:0);
   }
    public int minTime(int n, int[][] edges, List<Boolean> hasApple) {
        List<Edge> graph[]=new ArrayList[n];
        for(int i=0;i<n;i++){
            graph[i]=new ArrayList<>();
        }
        for(int arr[]:edges){
            int s=arr[0];
            int d=arr[1];
            graph[s].add(new Edge(s,d));
            graph[d].add(new Edge(d,s));
        }
        visit=new boolean[n];
        int res=dfs(graph,0,-1,hasApple);
        return res==0?0:res-2;
    }
}