import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public class MinimumAbsoluteDifference {
        public static void main(String[] args) {
            Solution solution = new Solution();

            int[] arr = {4, 2, 1, 3};

            List<List<Integer>> result = solution.minimumAbsDifference(arr);
            System.out.println(result);
        }
    }
    class Solution {
    public List<List<Integer>> minimumAbsDifference(int[] arr) {
        Arrays.sort(arr);
        List<List<Integer>> res = new ArrayList<>();
        int min = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length - 1; i++) {
            int diff = arr[i+1] - arr[i];
            if (diff < min) {
                min = diff;
                res.clear();
                res.add(Arrays.asList(arr[i], arr[i+1]));
            }
            else if (diff == min) {
                res.add(Arrays.asList(arr[i], arr[i+1]));
            }
        }
        return res;
    }
}
