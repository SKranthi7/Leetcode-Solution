class Solution {
    public long subArrayRanges(int[] nums) {
        int n=nums.length;
        long sum=0;
        for(int i=0;i<n;i++){
            int min=nums[i];
            int max=nums[i];
            long c=0;
            for(int j=i;j<n;j++){
                min=Math.min(min,nums[j]);
                max=Math.max(max,nums[j]);
                c+=(max-min);
            }
            sum+=c;
        }
        return sum;
    }
}