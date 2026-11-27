import java.util.ArrayList;
import java.util.List;

public class kidsWithCandies {
    public static void main(String[] args) {
        Solution solution = new Solution();

        // Test Case 1
        int[] candies1 = {2, 3, 5, 1, 3};
        System.out.println(solution.kidsWithCandies(candies1, 3));

        // Test Case 2
        int[] candies2 = {4, 2, 1, 1, 2};
        System.out.println(solution.kidsWithCandies(candies2, 1));

        // Test Case 3
        int[] candies3 = {12, 1, 12};
        System.out.println(solution.kidsWithCandies(candies3, 10));
    }
}

class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int maxCandies = 0;
        List<Boolean> result = new ArrayList<>();

        for(int i = 0; i < candies.length; i++){
            maxCandies = Math.max(maxCandies, candies[i]);
        }

        for(int i = 0; i < candies.length; i++){
            int total = candies[i] + extraCandies;

            if (total >= maxCandies){
                result.add(true);
            } else {
                result.add(false);
            }
        }
        return result;
    }
}
