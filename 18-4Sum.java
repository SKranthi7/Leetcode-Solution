class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        List<List<Integer>> ans=new ArrayList<>();
        int n=nums.length;
        for(int i=0;i<n-3;i++){
            if(i>0 && nums[i]==nums[i-1]) continue;
            for(int j=i+1;j<n-2;j++){
                if(j>i+1 && nums[j]==nums[j-1]) continue;
                long rem=(long)target-nums[i]-nums[j];
                int l=j+1;
                int r=n-1;
                
                while(l<r){
                    long sum=(long)nums[l]+nums[r];
                    if(sum==rem){
                        List<Integer> temp=new ArrayList<>();
                        temp.add(nums[i]);
                        temp.add(nums[j]);
                        temp.add(nums[l]);
                        temp.add(nums[r]);
                        ans.add(temp);
                        l++;
                        r--;
                        while(l<r &&nums[l]==nums[l-1]) l++;
                        while(l<r && nums[r]==nums[r+1]) r--;
                    }
                    else if(sum>rem){
                        r--;
                    }else{
                        l++;
                    }
                }
                
                
            }
        }
        return ans;
    }
}