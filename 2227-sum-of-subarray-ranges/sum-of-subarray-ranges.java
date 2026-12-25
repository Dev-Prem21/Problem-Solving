class Solution {
    public long subArrayRanges(int[] nums) {
        long ans = 0;
        int n = nums.length;
        for(int i=0;i<n;i++){
            int maxi = nums[i];
            int mini = Integer.MAX_VALUE;
            for(int j=i;j<n;j++){
                mini = Math.min(mini,nums[j]);
                maxi = Math.max(maxi,nums[j]);
                ans+=(maxi-mini);
            }
        }
        return ans;
    }
}