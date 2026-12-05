class Solution {
    public String resultingString(String s) {
        Stack<Character> stck=new Stack<>();
        for(char ch:s.toCharArray()){
            int l=ch-'a';
            int r=(ch-'a'+1)%26;
            char left=(l==0)?'z':(char)(ch-1);
            char right=(char)('a'+r);
            //System.out.println(left+"  "+right);
            boolean can=false;
            if(!stck.isEmpty() && (right==stck.peek() || left==stck.peek())){
                can=true;
                stck.pop();
            }
            if(!can){
                // System.out.println(ch);
                stck.push(ch);
            }
        }
        StringBuilder str=new StringBuilder();
        for(char ch:stck){
            str.append(ch);
        }
        return str.toString();
    }
}