import java.util.Arrays;

public class MoveZeroes {
    public static void main(String[] args) {
        Solution solution = new Solution();

        int[][] testCases = {
                {0, 1, 0, 3, 12},
                {0},
                {1},
                {0, 0, 0, 0},
                {1, 2, 3, 4, 5},
                {0, 0, 1, 2, 3},
                {1, 2, 3, 0, 0},
                {0, 1, 0, 2, 0, 3},
                {-1, 0, -2, 0, 3},
                {0, 2, 2, 0, 1, 1}
        };

        for (int i = 0; i < testCases.length; i++) {
            System.out.println("Test Case " + (i + 1));
            System.out.println("Input: " + Arrays.toString(testCases[i]));

            solution.moveZeroes(testCases[i]);

            System.out.println("Output: " + Arrays.toString(testCases[i]));
            System.out.println();
        }
    }
}

class Solution {
    public void moveZeroes(int[] nums) {
        int left = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                int temp = nums[i];
                nums[i] = nums[left];
                nums[left] = temp;
                left++;
            }
        }
    }
}