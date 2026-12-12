class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        long min=(long)nums[0]*nums[nums.length-1];
        long max=(long)nums[nums.length-2]*nums[nums.length-1];
        long m=(long)nums[0]*nums[1];
       if(min<0)
       min=-min;
        return (long)Math.max(max,Math.max(m,min))*100000;
    }
}