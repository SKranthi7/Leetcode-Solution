class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        int c=0;
        List<Integer> l=new ArrayList<>(map.values());
        Collections.sort(l);
        c=l.size()-k;
        if(c<=0)
        return 0;
        int ans=0;
        for(int i=0;i<c;i++){
            ans+=l.get(i);
        }
        return ans;
    }
}