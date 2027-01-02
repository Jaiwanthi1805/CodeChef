class Solution {
    public int countNonMinimum(int[] nums) {

        if (nums.length == 0) {
            return 0;
        }

        int minimum = nums[0];
        int countMin = 0;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] < minimum) {
                minimum = nums[i];
            }
        }

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == minimum) {
                countMin++;
            }
        }

        return nums.length - countMin;
    }
}