class Solution {
    List<String> ans;
    void generate(int n,String s,int oc,int cc){
        if(s.length()==n*2){
            ans.add(s);
            return;
        }
        if(oc<n){
            generate(n,s+"(",oc+1,cc);
        }
        if(cc<oc){
            generate(n,s+")",oc,cc+1);
        }
    }
    public List<String> generateParenthesis(int n) {
        ans=new ArrayList<>();
        generate(n,"",0,0);
        return ans;
    }
}