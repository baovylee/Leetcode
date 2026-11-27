public class GCDStrings {
    public static void main(String[] args) {
        Solution solution = new Solution();

        String str1 = "ABCABC";
        String str2 = "ABC";

        String result = solution.gcdOfStrings(str1, str2);
        System.out.println(result);
    }
}

     class Solution {
        public String gcdOfStrings(String str1, String str2) {
            String result = "";
            int min = Math.min(str1.length(), str2.length());
            for (int i = 1; i <= min; i++) {
                String candidate = str1.substring(0,i);
                // Kiểm tra có chia hết hay ko (vd: 6 % 1 = 6 (khác 0 nên false) || 3 % 1 = 3 --> điều kiện false nên ko chạy continue
                // Sử dụng OR chỉ cần 1 trong 2 string ko chia hết thì candidate ko hợp lệ
                if(str1.length() % i != 0 || str2.length() % i != 0){ // if ở đây true
                    continue; // thực hiện continue, phần code tiếp theo bị bỏ qua
                }

                // tính số lần lặp
                int count1 = str1.length() / i;
                int count2 = str2.length() / i;

                String test1 = candidate.repeat(count1);
                String test2 = candidate.repeat(count2);

                if (test1.equals(str1) && test2.equals(str2)) {
                    result = candidate;
                }
            }
            return result;
        }
    }

