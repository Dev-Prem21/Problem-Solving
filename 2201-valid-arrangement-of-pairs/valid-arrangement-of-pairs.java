class Solution {
    public int[][] validArrangement(int[][] pairs) {
        int n = pairs.length;
        Map<Integer, Integer> indeg = new HashMap<>();
        Map<Integer, Integer> outdeg = new HashMap<>();
        Map<Integer, List<Integer>> graph = new HashMap<>();
        for (int[] p : pairs){
            int u = p[0];
            int v = p[1];
            graph.putIfAbsent(u, new ArrayList<>());
            graph.get(u).add(v);
            outdeg.put(u, outdeg.getOrDefault(u, 0) + 1);
            indeg.put(v, indeg.getOrDefault(v, 0) + 1);
        }

        int start = pairs[0][0];
        for (int node : outdeg.keySet()){
            if (outdeg.getOrDefault(node,0)-indeg.getOrDefault(node, 0) == 1){
                start = node;
                break;
            }
        }
        Stack<Integer> st = new Stack<>();
        List<Integer> path = new ArrayList<>();
        st.push(start);
        while (!st.isEmpty()){
            int u = st.peek();
            if (graph.containsKey(u) && !graph.get(u).isEmpty()){
                List<Integer> nbrs = graph.get(u);
                int v = nbrs.remove(nbrs.size()-1);
                st.push(v);
            } else{
                path.add(st.pop());
            }
        }
        Collections.reverse(path);
        int[][] ans = new int[n][2];
        for (int i=0;i<n;i++){
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }
        return ans;
    }
}