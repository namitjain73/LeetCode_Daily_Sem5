// Last updated: 12/30/2026, 2:43:42 PM
1class Solution {
2    public String kthDistinct(String[] arr, int k) {
3        LinkedHashMap<String,Integer> map = new LinkedHashMap<>();
4        int n = arr.length;
5        for(int i = 0 ;i  < n ; i++){
6            if(!map.containsKey(arr[i])){
7                map.put(arr[i] , 1);
8            }else map.put(arr[i],map.get(arr[i])+1);
9        }
10
11        for(String key : map.keySet()){
12            if(k == 1 && map.get(key) == 1) return key;
13            else if(map.get(key) == 1) k--;
14        }
15        return "";
16
17    }
18}