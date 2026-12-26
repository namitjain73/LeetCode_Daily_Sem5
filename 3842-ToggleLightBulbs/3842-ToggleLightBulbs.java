// Last updated: 12/26/2026, 10:31:04 PM
1class Solution {
2    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
3        TreeMap<Integer,Integer> map = new TreeMap<>();
4        List<Integer> ll = new ArrayList<>();
5
6        for(int i = 0 ; i < bulbs.size() ; i++){
7            if(!map.containsKey(bulbs.get(i))) map.put(bulbs.get(i),1);
8            else {
9                if(map.get(bulbs.get(i)) == 0) map.put(bulbs.get(i) , 1);
10                else map.put(bulbs.get(i) , 0);
11            }
12        }
13
14        for(int key : map.keySet()){
15            if(map.get(key) == 1){
16                ll.add(key);
17            }
18        }
19        return ll;
20    }
21}