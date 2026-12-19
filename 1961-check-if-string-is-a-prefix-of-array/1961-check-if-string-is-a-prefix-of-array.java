class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int sublen = 0;

        for (String word : words) {
            if (sublen + word.length() > s.length()) {
                return false;
            }

            if (!s.substring(sublen, sublen + word.length()).equals(word)) {
                return false;
            }

            sublen += word.length();

            if (sublen == s.length()) {
                return true;
            }
        }

        return false;
    }
}