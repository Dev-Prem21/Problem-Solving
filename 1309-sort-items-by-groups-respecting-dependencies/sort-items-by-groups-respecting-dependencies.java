class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        List<Integer>[] itemGraph = new ArrayList[n];
        int totalGroups = m;
        for (int i = 0;i<n;i++){
            if (group[i] == -1) {
                group[i] = totalGroups++;
            }
        }
        int[] itemIndegree = new int[n];
        for(int i=0;i<n;i++){
            itemGraph[i] = new ArrayList<>();
        }
        for(int item = 0;item<n;item++){
            for (int prev : beforeItems.get(item)){
                itemGraph[prev].add(item);
                itemIndegree[item]++;
            }
        }
        List<Integer>[] groupGraph = new ArrayList[totalGroups];
        int[] groupIndegree = new int[totalGroups];

        for (int i=0;i<totalGroups;i++){
            groupGraph[i] = new ArrayList<>();
        }
        for (int item = 0; item < n; item++) {
            for (int prev : beforeItems.get(item)) {
                if (group[prev] != group[item]) {
                    groupGraph[group[prev]].add(group[item]);
                    groupIndegree[group[item]]++;
                }
            }
        }
        List<Integer> itemOrder = topoSort(itemGraph, itemIndegree, n);
        List<Integer> groupOrder = topoSort(groupGraph, groupIndegree, totalGroups);
        if (itemOrder.size()!=n) return new int[0];
        if (groupOrder.size() != totalGroups) return new int[0];

        Map<Integer, List<Integer>> groupItems = new HashMap<>();
        for (int item : itemOrder){
            groupItems.computeIfAbsent(group[item],k -> new ArrayList<>()).add(item);
        }
        List<Integer> ans = new ArrayList<>();
        for (int grp : groupOrder){
            ans.addAll(
                    groupItems.getOrDefault(
                            grp,
                            new ArrayList<>()));
        }
        int[] res = new int[n];
        for (int i = 0; i < n; i++) {
            res[i] = ans.get(i);
        }
        return res;
    }

    private List<Integer> topoSort(
            List<Integer>[] graph,
            int[] indegree,
            int size) {

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) {
                q.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>();

        while (!q.isEmpty()) {

            int curr = q.poll();
            order.add(curr);

            for (int next : graph[curr]) {

                indegree[next]--;

                if (indegree[next] == 0) {
                    q.offer(next);
                }
            }
        }

        return order;
    }
}