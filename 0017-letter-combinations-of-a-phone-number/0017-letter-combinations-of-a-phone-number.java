class Solution {
    public List<String> letterCombinations(String digits) {
        ArrayList<ArrayList<String>> arr = new ArrayList<>();

        arr.add(new ArrayList<>(Arrays.asList("a","b","c")));
        arr.add(new ArrayList<>(Arrays.asList("d","e","f")));
        arr.add(new ArrayList<>(Arrays.asList("g","h","i")));
        arr.add(new ArrayList<>(Arrays.asList("j","k","l")));
        arr.add(new ArrayList<>(Arrays.asList("m","n","o")));
        arr.add(new ArrayList<>(Arrays.asList("p","q","r","s")));
        arr.add(new ArrayList<>(Arrays.asList("t","u","v")));
        arr.add(new ArrayList<>(Arrays.asList("w","x","y","z")));

        ArrayList<String> sol = new ArrayList<>();

        if(digits.length() == 0) {
            return sol;
        }

        sol.add("");

        for(int i = 0; i < digits.length(); i++) {

            ArrayList<String> temp = new ArrayList<>();

            for(String s : sol) {
                for(String mh : arr.get(digits.charAt(i)-'2')) {

                    temp.add(s + mh);

                }
            }

            sol = temp;
        }
        
        return sol;
     
    }
}