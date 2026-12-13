class Solution {
    public int maximalSquare(char[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;
        int result = 0;
        int[][] ans = new int[n+1][m+1];
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                if(matrix[i-1][j-1]=='1'){
                    ans[i][j]=Math.min(Math.min(ans[i-1][j-1],ans[i-1][j]),ans[i][j-1])+1;
                    result = Math.max(result,ans[i][j]);
                }
            }
        }
        return result*result;
    }
}