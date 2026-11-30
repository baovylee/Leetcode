public class ReverseWordsInAString {
    public static void main(String[] args) {
        Solution solution = new Solution();

        // Test Case 1: Normal string
        System.out.println(solution.reverseWords("the sky is blue"));

        // Test Case 2: Leading and trailing spaces
        System.out.println(solution.reverseWords("  hello world  "));

        // Test Case 3: Multiple spaces between words
        System.out.println(solution.reverseWords("a good   example"));

        // Test Case 4: Single word
        System.out.println(solution.reverseWords("hello"));

        // Test Case 5: All types of extra spaces
        System.out.println(solution.reverseWords("  Java   is  fun  "));

        // Test Case 6: Letters and numbers
        System.out.println(solution.reverseWords("Java 123 Python 456"));
    }
}
    class Solution {
        public String reverseWords(String s) {

            s = s.trim();

            String[] str = s.split("\\s+");

            StringBuilder result = new StringBuilder();

            for (int i = str.length - 1; i >= 0; i--) {
                result.append(str[i]);

                if (i > 0) {
                    result.append(" ");
                }
            }
            return result.toString();
        }
    }

