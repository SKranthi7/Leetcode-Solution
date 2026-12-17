class Solution {
    public int longestArithmetic(int[] nums) {
        int n=nums.length;
        int[] right=new int[n];
        int[] left=new int[n];
        Arrays.fill(left,1);
        Arrays.fill(right,1);
        int pre=nums[1]-nums[0];
        int max=1;
        for(int i=1;i<n;i++){
            int d=nums[i]-nums[i-1];
            if(pre==d){
                left[i]=left[i-1]+1;
            }
            else{
                pre=d;
                left[i]=2;
            }
            max=Math.max(max,left[i]);
        }
         pre=nums[n-1]-nums[n-2];
        for(int i=n-2;i>=0;i--){
            int d=nums[i+1]-nums[i];
            if(pre==d){
                right[i]=right[i+1]+1;
            }
            else{
                pre=d;
                right[i]=2;
            }
        }
        int ans=Math.min(max+1,n);
        for(int i=1;i<n-1;i++){
            int diff=nums[i+1]-nums[i-1];
            if(diff%2==0){
                diff/=2;
                int len=3;
                if(i>1&&nums[i-1]-nums[i-2]==diff){
                    len+=left[i-1]-1;
                }
                if(i<n-2&&nums[i+2]-nums[i+1]==diff){
                    len+=right[i+1]-1;
                }
                ans=Math.max(ans,len);
            }
        }
        return ans;


    }
}