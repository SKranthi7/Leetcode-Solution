class Solution {
    public int maxProduct(int[] nums) {
        long[] dp=new long[nums.length+1];
        dp[0]=nums[0];
        for(int i=1;i<nums.length;i++){
            dp[i]=Math.max(nums[i],dp[i-1]*nums[i]);
        }
        long ans=0;
        for(long i:dp){
            ans=Math.max(ans,i);
        }
        return (int)ans;
    }
}