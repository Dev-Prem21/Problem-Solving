class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> list = new ArrayList<>();
        Collections.sort(bulbs);
        int n = bulbs.size();
        int i=0;
        while(i<n){
            if(i+1==n || (i+1<n && bulbs.get(i)!=bulbs.get(i+1))){
                list.add(bulbs.get(i));
                i++;
            }
            else{
                i+=2;
            }
        }
        return  list;
    }
}