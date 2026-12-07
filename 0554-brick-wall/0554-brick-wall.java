class Solution {
    public int leastBricks(List<List<Integer>> list) {
        int max=0;
        HashMap<Long,Integer> map=new HashMap<>();
        for(int i=0;i<list.size();i++){
            long sum=0;
            for(int j=0;j<list.get(i).size()-1;j++){
                sum+=list.get(i).get(j);
                map.put(sum,map.getOrDefault(sum,0)+1);
                max=Math.max(map.get(sum),max);
                // System.out.println(max);
            }
        }
        return list.size()-max;
    }
}