class Solution {
    public String replaceDigits(String s) {
        StringBuilder str=new StringBuilder();
        for(int i=0;i<s.length();i+=2){
            char ch=s.charAt(i);
            if(i+1<s.length()){
            int sh=s.charAt(i+1)-'0';
            char next=(char)(ch+sh);
            str.append(ch).append(next);}
            else{
                str.append(ch);
            }
        }
        return str.toString();
    }
}