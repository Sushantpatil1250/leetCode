
class Solution {
    public int minimumAverageDifference(int[] nums) {

        long sum = 0;
        long min = Long.MAX_VALUE;

        for (int i = 0; i < nums.length; i++) {
            sum = sum + nums[i];
        }

        long lf = 0;
        long rf = 0;
        int ans = 0;

        for (int i = 0; i < nums.length; i++) {

            lf = lf + nums[i];
            rf = sum - lf;

            long left = lf / (i + 1);

            long right = 0;

            if (i != nums.length - 1) {
                right = rf / (nums.length - i - 1);
            }

            long diff = Math.abs(left - right);

            if (diff < min) {
                min = diff;
                ans = i;
            }
        }

        return ans;
    }
}
