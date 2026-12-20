class Solution {
    public int countGoodArrays(int[] nums) {
        int M=1000000007;
        int n=nums.length;
        int[] dp=new int[102];
        for(int i=1;i<=nums[0];i++){
            dp[i]=1;
        }
        for(int i=1;i<n;i++){
            int[] nt=new int[102];
            for(int j=1;j<=nums[i];j++){
                long c=dp[j];
                c+=dp[j-1];
                c+=dp[j+1];
                nt[j]=(int)(c%M);
            }
            dp=nt;
        }
        long sum=0;
        for(int i=1;i<=100;i++){
            sum=(sum+dp[i])%M;
        }
        return (int)sum;
    }
}