class Solution {
    public long extremumRatioSum(int[] nums) {
        long sum=0;
        int n=nums.length;
        long c=0;
        for(int i=0;i<n;i++){
            if(i>0&&nums[i]==nums[i-1]){
                c++;
            }
            else{
                c=1;
            }
            sum+=c;
        }
        return sum;
    }
}