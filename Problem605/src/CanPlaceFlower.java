public class CanPlaceFlower {
    public static void main(String[] args) {
        Solution solution = new Solution();

        // Test Case 1
        int[] flowerbed1 = {1, 0, 0, 0, 1};
        System.out.println(solution.canPlaceFlowers(flowerbed1, 1));

        // Test Case 2
        int[] flowerbed2 = {1, 0, 0, 0, 1};
        System.out.println(solution.canPlaceFlowers(flowerbed2, 2));

        // Test Case 3
        int[] flowerbed3 = {0, 0, 1, 0, 0};
        System.out.println(solution.canPlaceFlowers(flowerbed3, 2));
    }
}
    class Solution {
        public boolean canPlaceFlowers(int[] flowerbed, int n) {
            // flowerbed = 0 or 1
            // n is a new flower (flower need to be planted)
            // 0 is empty, 1 is not empty
            // return true if new flowers can be planted
            // no-adjacent-flowers

            //flowerbed[i-1]: check the left side
            // flowberbed[i+1]: check the right side

            for (int i = 0; i < flowerbed.length; i++) {
                // check current position
                if (flowerbed[i] == 1) {
                    continue;
                }
                // check left neighbor
                if (i > 0 && flowerbed[i-1] == 1) {
                    continue;
                }
                // check right neighbor
                if (i < (flowerbed.length - 1) && flowerbed[i+1]== 1) {
                    continue;
                }
                // plant a flower if possible
                flowerbed[i] = 1;
                n--;
            }
            return n < 1;
        }
    }
