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
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n=s.length();
        Union un=new Union(n);
        for(int i=0;i<pairs.size();i++){
            un.union(pairs.get(i).get(0),pairs.get(i).get(1));
        }
        List<Integer> list[]=new ArrayList[n];
        List<Character> ch[]=new ArrayList[n];
        for(int i=0;i<n;i++){
            list[i]=new ArrayList<>();
            ch[i]=new ArrayList<>();
        }
        for(int i=0;i<n;i++){
            int x=un.find(i);
            char c=s.charAt(i);
            list[x].add(i);
            ch[x].add(c);
        }
        for(int i=0;i<n;i++){
            if(ch[i].size()>=1){
                Collections.sort(ch[i]);
            }
        }
        StringBuilder str=new StringBuilder();
        char arr[]=new char[n];
        for(int i=0;i<n;i++){
            for(int j=0;j<ch[i].size();j++){
                int idx=list[i].get(j);
                arr[idx]=ch[i].get(j);
            }
        }
        for(int i=0;i<n;i++){
            str.append(arr[i]);
        }
        return str.toString();

            }
}