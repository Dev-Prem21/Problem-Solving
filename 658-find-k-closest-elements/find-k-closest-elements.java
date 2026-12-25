class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int n = arr.length;
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b)->{
            if(Math.abs(a-x)==Math.abs(b-x)){
                return Integer.compare(a,b);
            }
            return Integer.compare(Math.abs(a-x),Math.abs(b-x));
        });
        for(int i : arr){
            pq.add(i);
        }
        List<Integer> list = new ArrayList<>();
        for(int i=0;i<k;i++){
            list.add(pq.poll());
        }
        Collections.sort(list);
        return list;
    }
}