class Solution {
    public List<List<Integer>> getAncestors(int n, int[][] edges) {
        List<Integer> arr[]=new ArrayList[n];
        HashSet<Integer> ans[]=new HashSet[n];
        int degree[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=new ArrayList<>();
            ans[i]=new HashSet<>();
        }
        for(int curr[]:edges){
            int src=curr[0];
            int dst=curr[1];
            arr[src].add(dst);
            degree[dst]++;
        }
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<n;i++){
            if(degree[i]==0){
                q.add(i);
            }
        }
        while(!q.isEmpty()){
            int curr=q.poll();
            for(int edge:arr[curr]){
                ans[edge].add(curr);
                ans[edge].addAll(ans[curr]);
                // Collections.sort(ans[edge]);
                degree[edge]--;
                if(degree[edge]==0){
                    q.add(edge);
                }
            }
        }
        List<List<Integer>> list=new ArrayList<>();
        for(int i=0;i<n;i++){
            List<Integer> curr=new ArrayList<>();
            for(int x:ans[i]){
                curr.add(x);
            }
            Collections.sort(curr);
            list.add(curr);
        }
        return list;
    }
}