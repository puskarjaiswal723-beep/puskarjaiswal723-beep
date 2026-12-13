class Solution {
    int prism(List<List<int[]>>list){
        int n=list.size();
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->Integer.compare(a[1],b[1]));
        boolean visit[]=new boolean[n];
        int total=0;
        pq.add(new int[]{0,0});
        while(!pq.isEmpty()){
            int curr[]=pq.poll();
            int node=curr[0];
            int wt=curr[1];
            if(visit[node]){
                continue;
            }
            visit[node]=true;
            total+=wt;
            for(int arr[]:list.get(node)){
                int next=arr[0];
                int wtn=arr[1];
                if(!visit[next]){
                    pq.add(new int[]{next,wtn});
                }
            }
        }
        return total;
    }
    public int minCostConnectPoints(int[][] points) {
        List<List<int[]>> list=new ArrayList<>();
        int n=points.length;
        for(int i=0;i<n;i++){
            int x1=points[i][0];
            int y1=points[i][1];
            List<int[]> curr=new ArrayList<>();
            for(int j=0;j<n;j++){
                if(i==j){
                    continue;
                }
                int x2=points[j][0];
                int y2=points[j][1];
                int wt=Math.abs(x1-x2)+Math.abs(y1-y2);
                curr.add(new int[]{j,wt});
            }
            list.add(curr);
        }
        return prism(list);
    }
}