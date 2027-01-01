class Solution {
    boolean check(String s,String g,int k){
        int n=g.length();
        for(int i=k;i<n+k;i++){
            char ch1=s.charAt(i%n);
            char ch2=g.charAt(i-k);
            if(ch1!=ch2){
                return false;
            }
        }
        return true;
    }
    public boolean rotateString(String s, String goal) {
        int n=s.length();
        int m=goal.length();
        if(n!=m){
            return false;
        }
        return (s+s).contains(goal);
    }
}