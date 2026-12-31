class Solution {
    public int findCenter(int[][] edges) {
        int[] x = edges[0];
        int[] y = edges[1];
        for(int i=0;i<2;i++){
            if(x[i]==y[1-i] || x[i]==y[i]) return x[i];
        }
        return 0;
    }
}