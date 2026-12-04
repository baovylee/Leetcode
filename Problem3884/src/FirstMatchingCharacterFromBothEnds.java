public class FirstMatchingCharacterFromBothEnds {
    public static void main(String[] args) {
        Solution solution = new Solution();

        String s = "abcacbd";

        int result = solution.firstMatchingIndex(s);
        System.out.println(result);
    }
}

    class Solution {
        public int firstMatchingIndex(String s) {
            for (int i = 1; i < s.length(); i++) {
                if (s.charAt(i) == s.charAt(s.length() - 1 - i)) {
                    return i;
                }
            }
            return -1;
        }
    }