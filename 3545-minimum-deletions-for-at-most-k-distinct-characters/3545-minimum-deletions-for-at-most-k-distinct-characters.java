class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map = new HashMap<>();
        for(char ch:s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        int[] arr = new int[map.size()];
        int count = 0;
        for(char ch:map.keySet()){
            arr[count++]=map.get(ch);
        }
        Arrays.sort(arr);
        int size = arr.length-k;
        int sum = 0;
        for(int i=0;i<arr.length-k;i++){
            sum+=arr[i];
        }
        return sum;
    }
}