class Solution {
    public int minPairSum(int[] nums) {
        int n=nums.length;
        Arrays.sort(nums);
        int ans=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
           ans=Math.max(ans,nums[n-i-1]+nums[i]);
        }
        return ans;
    }
}