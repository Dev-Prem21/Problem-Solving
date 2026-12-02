class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        Map<Integer,List<Integer>> list = new HashMap<>();
        int n = s.length();
        for(int i=0;i<n;i++){
            list.put(i,new ArrayList<>());
        }
        for(List<Integer> x : pairs){
            list.get(x.get(0)).add(x.get(1));
            list.get(x.get(1)).add(x.get(0));
        }
        StringBuilder sb = new StringBuilder();
        boolean[] visited = new boolean[n];
        char[] ans =new char[n]; 
        for(int i=0;i<n;i++){
            if(!visited[i]){
                bfs(i,list,s,visited,ans);
            }
        }
        return new String(ans);
    }
    private void bfs(int m,Map<Integer,List<Integer>> list, String s,boolean[] visited,char[] ans){
        List<Integer> help = new ArrayList<>();
        Queue<Integer> q = new LinkedList<>();
        int n = s.length();
        q.add(m);
        visited[m]=true;
        help.add(m);
        while(!q.isEmpty()){
            int p = q.poll();
            for(int i : list.get(p)){
                if(!visited[i]){
                    q.add(i);   
                    help.add(i);
                    visited[i]=true;
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        for(int i : help){
            sb.append(s.charAt(i));
        }
        char[] arr = sb.toString().toCharArray();
        Collections.sort(help);
        Arrays.sort(arr);
        int j=0;
        for(int i : help){
            ans[i]=arr[j++];
        }
    }
}