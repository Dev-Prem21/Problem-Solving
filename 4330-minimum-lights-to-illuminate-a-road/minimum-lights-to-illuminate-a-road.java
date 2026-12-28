class Solution {
    public int minLights(int[] lights) {
         int n = lights.length;
        int[] diff = new int[n + 1];
        boolean[] test = new boolean[n];

        for (int i = 0; i < n; i++) {
            if (lights[i] == 0) continue;

            int x = Math.max(0, i - lights[i]);
            int y = Math.min(n - 1, i + lights[i]);

            diff[x]++;
            diff[y + 1]--;
        }

        int sum = 0;

        for (int i = 0; i < n; i++) {
            sum += diff[i];

            if (sum > 0) {
                test[i] = true;
            }
        }
        int ans = 0;
        for(int i=0;i<n;i++){
            if(!test[i]){
                ans++;
                int pos = Math.min(n-1,i+1);
                for(int j=i;j<=Math.min(n-1,pos+1);j++){
                    test[j]=true;
                }
            }
        }
        return ans;
    }
}