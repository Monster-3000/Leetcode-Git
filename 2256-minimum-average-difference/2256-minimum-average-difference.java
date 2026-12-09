
class Solution {
    public int minimumAverageDifference(int[] nums) {

        long leftsum = 0;
        long rightsum = 0;

        long min = Long.MAX_VALUE;
        int ans = 0;

        int n = nums.length;

        for (int i = 0; i < n; i++) {
            rightsum += nums[i];
        }

        for (int i = 0; i < n; i++) {

            leftsum += nums[i];
            rightsum -= nums[i];

            long leftavg = leftsum / (i + 1);

            long rightavg = 0;

            if (i != n - 1) {
                rightavg = rightsum / (n - i - 1);
            }

            long diff = Math.abs(leftavg - rightavg);

            if (diff < min) {
                min = diff;
                ans = i;
            }
        }

        return ans;
    }
}
