public class MergeStringAlternately {
    public static void main(String[] args) {
        Solution solution = new Solution();

        // Test Case 1
        System.out.println(solution.mergeAlternately("abc", "pqr"));

        // Test Case 2
        System.out.println(solution.mergeAlternately("ab", "pqrs"));

        // Test Case 3
        System.out.println(solution.mergeAlternately("abcd", "pq"));
    }
}

class Solution {
    public String mergeAlternately(String word1, String word2) {
        int a = word1.length();
        int b = word2.length();

        StringBuilder result = new StringBuilder();

        int c = 0;
        int d = 0;

        while (c < a || d < b) {
            if (c < a) {
                result.append(word1.charAt(c++));
            }
            if (d < b) {
                result.append(word2.charAt(d++));
            }
        }

        return result.toString();
    }
}
