class Solution {
    public int minDeletion(String s, int k) {
        int arr[]=new int[26];
        int total=0;
        for(char ch:s.toCharArray()){
            int idx=ch-'a';
            if(arr[idx]==0){
                total++;
            }
            arr[idx]++;
        }
        Arrays.sort(arr);
        if(total==k){
            return 0;
        }
        int min=0;
        for(int i=0;i<26;i++){
            if(arr[i]==0){
                continue;
            }
            total--;
            min+=arr[i];
            if(total==k){
                return min;
            }
        }
    return 0;}
}