public class IncreasingTripletSubsequence {
    public static void main(String[] args) {
        Solution solution = new Solution();

        int[] nums1 = {1,2,3,4,5};
        int[] nums2 = {5,4,3,2,1};
        int[] nums3 = {2,1,5,0,4,6};

        System.out.println(solution.increasingTriplet(nums1));
        System.out.println(solution.increasingTriplet(nums2));
        System.out.println(solution.increasingTriplet(nums3));
    }
}

class Solution {
    public boolean increasingTriplet(int[] nums) {
        int first = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;

        for (int num : nums) {
            if (num <= first) {
                first = num;
            } else if (num <= second) {
                second = num;
            } else {
                return true;
            }
        }
        return false;
    }
}
