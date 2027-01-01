class Solution {
    public int maxStarSum(int[] vals, int[][] edges, int k) {
        int n = vals.length;

        List<Integer>[] adj = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            adj[i] = new ArrayList<>();
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            adj[u].add(vals[v]);
            adj[v].add(vals[u]);
        }

        int ans = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            adj[i].sort(Collections.reverseOrder());

            int sum = vals[i];

            for (int j = 0; j < Math.min(k, adj[i].size()); j++) {
                if (adj[i].get(j) <= 0) break;

                sum += adj[i].get(j);
            }

            ans = Math.max(ans, sum);
        }

        return ans;
    }
}