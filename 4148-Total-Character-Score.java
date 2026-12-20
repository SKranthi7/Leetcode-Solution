class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int total=0;
        int[] map=new int[26];
        for(int i=0;i<chars.length();i++){
            int ch=chars.charAt(i)-'a';
            map[ch]=limits[i];
        }
        for(int i=0;i<word.length();i++){
            int ch=word.charAt(i)-'a';
            if(map[ch]>0){
                total+=1;
                map[ch]--;
            }
        }
        return total;
    }
}