class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int n = obstacleGrid.length;
        int m = obstacleGrid[0].length;
        if(obstacleGrid[n-1][m-1]==1) return 0;
        int[][] dp = new int[n][m];
        for(int[] x : dp){
            Arrays.fill(x,-1);
        }
        return helper(obstacleGrid,0,0,dp);
    }
    private int helper(int[][] obs,int i,int j,int[][] dp){
        int n = obs.length;
        int m = obs[0].length;
        if(i==n-1 && j==m-1){
            return 1;
        }
        if(obs[i][j]==1) return 0;
        if(dp[i][j]!=-1) return dp[i][j];
        int x = 0;
        int y = 0;
        if(i+1<n) x=helper(obs,i+1,j,dp);
        if(j+1<m) y=helper(obs,i,j+1,dp);
        return dp[i][j]=x+y;
    }
}