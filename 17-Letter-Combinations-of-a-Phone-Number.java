class Solution {
    List<String> ans;
    void solve(String digits,HashMap<Integer,Character[]> l,int idx,String s){
        if(s.length()==digits.length()){
            ans.add(s);
            return;
        }
        int ch=digits.charAt(idx)-'0';
        Character[] st=l.get(ch);
        for(int i=0;i<st.length;i++){
            solve(digits,l,idx+1,s+st[i]);
        }
    }
    public List<String> letterCombinations(String digits) {
        ans=new ArrayList<>();
        HashMap<Integer,Character[]> l=new HashMap<>();
        l.put(3,new Character[]{'d','e','f'});
        l.put(4,new Character[]{'g','h','i'});
        l.put(2,new Character[]{'a','b','c'});
        l.put(5,new Character[]{'j','k','l'});
        l.put(6,new Character[]{'m','n','o'});
        l.put(7,new Character[]{'p','q','r','s'});
        l.put(8,new Character[]{'t','u','v'});
        l.put(9,new Character[]{'w','x','y','z'});
        solve(digits,l,0,"");
        return ans;

    }
}