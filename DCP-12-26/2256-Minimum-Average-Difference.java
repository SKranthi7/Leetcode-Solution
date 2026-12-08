class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long[] p=new long[n];
        p[0]=nums[0];
        for(int i=1;i<n;i++){
            p[i]=nums[i]+p[i-1];
        }
        long[] avg=new long[n];
        int min=0;
        for(int i=0;i<n;i++){
            long start=p[i]/(i+1);
            long end=0;
            if(i!=n-1)
            end=(p[n-1]-p[i])/(n-1-i);
            avg[i]=Math.abs(start-end);
            if(avg[min]>avg[i]){
                min=i;
            }
        }
        return min;
    }
}