class MapSum {
    class Node{
        Node arr[]=new Node[26];
        int sum=0;
    }
    Node root=new Node();
    HashMap<String,Integer> map=new HashMap<>();
    public MapSum() {
        
    }
    
    public void insert(String key, int val) {
        Node curr=root;
        int prev=map.getOrDefault(key,0);
        int diff=val-prev;
        map.put(key,val);
        for(char ch:key.toCharArray()){
            int idx=ch-'a';
            if(curr.arr[idx]==null){
                curr.arr[idx]=new Node();
            }
            curr=curr.arr[idx];
            curr.sum+=diff;
        }
    }
    
    public int sum(String prefix) {
        Node curr=root;
        for(char ch:prefix.toCharArray()){
            int idx=ch-'a';
            if(curr.arr[idx]==null){
                return 0;
            }
            curr=curr.arr[idx];
        }
        return curr.sum;
    }
}

/**
 * Your MapSum object will be instantiated and called as such:
 * MapSum obj = new MapSum();
 * obj.insert(key,val);
 * int param_2 = obj.sum(prefix);
 */