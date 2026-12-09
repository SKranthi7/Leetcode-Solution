class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        HashMap<String,Integer> map=new HashMap<>();
        
        boolean[][] b=new boolean[128][128];
        for(int i=0;i<mappings.length;i++){
            int ch1=mappings[i][0];
            int ch2=mappings[i][1];
            b[ch1][ch2]=true;
        }
        int sl=sub.length();
        for(int i=0;i<=s.length()-sl;i++){
            String ch=s.substring(i,i+sl);
            boolean flag=false;
            for(int j=0;j<sl;j++){
                if(ch.charAt(j)==sub.charAt(j)||b[sub.charAt(j)][ch.charAt(j)]){
                    flag=true;
                }else{
                    flag=false;
                    break;
                }
            }
            if(flag){
                return true;
            }
        }
        return false;
    }
}