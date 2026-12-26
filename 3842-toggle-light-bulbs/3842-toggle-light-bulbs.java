class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int bulb:bulbs){
            map.put(bulb,map.getOrDefault(bulb,0)+1);
        }
        ArrayList<Integer> list = new ArrayList<>();
        for(int m:map.keySet()){
            if(map.get(m)%2!=0){
                list.add(m);
            }
        }
        Collections.sort(list);
        return list;
    }
}