public class ReverseVowelsOfString {
    public static void main(String[] args) {
        Solution solution = new Solution();

        String s = "IceCreAm";

        String result = solution.reverseVowels(s);
        System.out.println(result);
    }
}
        class Solution {
            public String reverseVowels(String s) {
                String vowels = "aeiouAEIOU";
                StringBuilder sb = new StringBuilder();

                for (int i = 0; i < s.length(); i++) {
                    if (vowels.indexOf(s.charAt(i)) != -1) {
                        sb.append(s.charAt(i));
                    }
                }

                StringBuilder result = new StringBuilder();
                int j = 0;

                for(int i = 0; i < s.length(); i++) {
                    if (vowels.indexOf(s.charAt(i)) != -1) {
                        result.append(sb.charAt(j));
                        j++;
                    } else {
                        result.append(s.charAt(i));
                    }
                }
                return result.toString();
            }
        }
