class Solution {
    public String resultingString(String s) {
        Stack<Integer> sk=new Stack<>();

        for(int i=0;i<s.length();i++){
            int ch=s.charAt(i)-'a';
            if(sk.isEmpty()){
                sk.push(ch);
            }
            
            else{
                if(Math.abs(ch-sk.peek())==1||(sk.peek()==0&&ch==25)||(sk.peek()==25&&ch==0)){
                    sk.pop();
                }
                else{
                    sk.push(ch);
                }
            }
        }
        StringBuilder sb=new StringBuilder();
        while(!sk.isEmpty()){
            sb.append((char)(sk.pop()+'a'));
        }
        return sb.reverse().toString();
    }
}