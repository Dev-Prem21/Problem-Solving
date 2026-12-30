class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;
        Map<String,Integer> map = new HashMap<>();
        for(int i=0;i<n;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        int count=0;
        for(String  key : arr){
            int val = map.get(key);
            if(val==1) count++;
            if(count==k) return key;
        }
        return "";
    }
}