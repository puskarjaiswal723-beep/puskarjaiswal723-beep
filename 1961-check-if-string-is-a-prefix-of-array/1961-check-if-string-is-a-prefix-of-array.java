class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int idx1=0;
        for(String str:words){
            int idx2=0;
            while(idx1<s.length() && idx2<str.length()){
                if(s.charAt(idx1)!=str.charAt(idx2)){
                    return false;
                }
                idx1++;
                idx2++;
            }
            if(idx1==s.length() && idx2==str.length()){
                return true;
            }
        }
    return false;}
}