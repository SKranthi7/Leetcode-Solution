class Solution {
    public int threeSumClosest(int[] nums, int target) {
        int ans=nums[0]+nums[1]+nums[2];
        Arrays.sort(nums);
        for(int i=0;i<nums.length-2;i++){
            
            int l=i+1;
            int r=nums.length-1;
            
            while(l<r){
                int sum=nums[l]+nums[r]+nums[i];
                if(Math.abs(sum-target)<=Math.abs(ans-target)){
                    ans=sum;
                }
                if (sum<target){
                    l++;
                }
                else{
                    r--;
                }
            }
            
        }
        return ans;
    }
}