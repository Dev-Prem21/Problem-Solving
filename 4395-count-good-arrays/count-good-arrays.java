class Solution {
    public int countGoodArrays(int[] nums) {
        int n = nums.length;
        int[][] dp = new int[n][104];
        for(int[] x : dp) Arrays.fill(x,-1);
        return helper(nums,0,0,dp)%1000000007;
    }
    private int helper(int[] nums,int i,int val,int[][] dp){
        int n = nums.length;
        if(i==n) return 1;
        if(dp[i][val]!=-1) return dp[i][val];
        long count = 0;
        int start = (i == 0) ? 1 : Math.max(1, val-1);
        int end = (i == 0) ? nums[i] : Math.min(nums[i], val+1);
        for(int j=start;j<=end;j++){
            if(i==0 || Math.abs(j-val)<=1){
                count = (count+helper(nums,i+1,j,dp))%1000000007;
            }
        }
        return dp[i][val]=(int)count;

    }
}