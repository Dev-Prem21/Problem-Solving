class Solution {
    public int[][] findFarmland(int[][] land){
        List<int[]> list = new ArrayList<>();
        int r = land.length;
        int c = land[0].length;
        boolean[][] visited = new boolean[r][c];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                int r1 = i;
                int c1 = j;
                if(!visited[i][j] && land[i][j]==1){
                    while(r1+1<r && land[r1+1][c1]==1) r1++;
                    while(c1+1<c && land[r1][c1+1]==1) c1++;
                    for(int k=i;k<=r1;k++)
                        for(int l=j;l<=c1;l++)
                            visited[k][l]=true;
                    list.add(new int[]{i,j,r1,c1});
                }
            }
        }
        return list.toArray(new int[list.size()][]);
    }
}