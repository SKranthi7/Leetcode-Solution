class Solution {
    public String largestOddNumber(String num) {
        int ans=0;
        int n=num.length();
        for(int i=n-1;i>=0;i--){
            String sub=num.substring(0,i+1);
            int a=Integer.parseInt(sub);
            if(a%2!=0){
                ans=Math.max(ans,a);
            }
        }
        return ans==0?"":String.valueOf(ans);
    }
}