class Solution {
    public int longestSubarray(int[] nums) {
        int n=nums.length;
        int[] pre=new int[n];
        int[] suf=new int[n];
        Arrays.fill(pre,1);
        Arrays.fill(suf,1);
        int max=1;
        for(int i=1;i<n;i++){
            if(nums[i-1]<=nums[i]){
                pre[i]=pre[i-1]+1;
            }
            max=Math.max(max,pre[i]);
        }
        for(int i=n-2;i>=0;i--){
            if(nums[i+1]>=nums[i]){
                suf[i]=suf[i+1]+1;
            }
        }
        int ans=Math.min(max+1,n);
        for(int i=1;i<n-1;i++){
            if(nums[i-1]<=nums[i+1]){
                ans=Math.max(ans,pre[i-1]+1+suf[i+1]);
            }
        }
        return ans;
        

    }
}