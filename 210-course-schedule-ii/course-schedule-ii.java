class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        Map<Integer,List<Integer>> list = new HashMap<>();
        int n = prerequisites.length;
        for(int i=0;i<numCourses;i++){
            list.put(i,new ArrayList<>());
        }
        for(int i=0;i<n;i++){
            int x = prerequisites[i][0];
            int y = prerequisites[i][1];
            list.get(y).add(x);
        }
        int[] indegree = new int[numCourses];
        for(int i=0;i<n;i++){
            indegree[prerequisites[i][0]]++;
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i=0;i<numCourses;i++){
            if(indegree[i]==0){
                q.add(i);
            }
        }
        int[] arr = new int[numCourses];
        List<Integer> ans = new ArrayList<>();  
        
        while(!q.isEmpty()){
            int x = q.poll();
            ans.add(x);
            for(int nei : list.get(x)){
                indegree[nei]--;
                if(indegree[nei] == 0){
                    q.add(nei);
                }
            }
        }
        if(ans.size()!=numCourses){
            return new int[0];
        }
        for(int i=0;i<numCourses;i++){
            arr[i]=ans.get(i);
        }
        return arr;
    } 
}