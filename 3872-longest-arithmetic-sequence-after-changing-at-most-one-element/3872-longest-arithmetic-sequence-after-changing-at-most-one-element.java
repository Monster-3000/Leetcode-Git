
class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        Arrays.fill(left, 2);
        Arrays.fill(right, 2);

        left[0] = 1;
        right[n-1] = 1;

        // Build left array
        for(int i = 2; i < n; i++) {
            if(nums[i] - nums[i-1] == nums[i-1] - nums[i-2]) {
                left[i] = left[i-1] + 1;
            }
        }

        // Build right array
        for(int i = n-3; i >= 0; i--) {
            if(nums[i+1] - nums[i] == nums[i+2] - nums[i+1]) {
                right[i] = right[i+1] + 1;
            }
        }

        int max = Math.max(left[n-2], right[1]) + 1;

        // Try replacing every middle element
        for(int i = 1; i < n-1; i++) {

            max = Math.max(max, left[i-1] + 1);
            max = Math.max(max, right[i+1] + 1);

            int diff = nums[i+1] - nums[i-1];

            if(diff % 2 == 0) {

                diff = diff / 2;

                int a = 1;
                int b = 1;

                if(i > 1 && nums[i-1] - nums[i-2] == diff) {
                    a = left[i-1];
                }

                if(i+2 < n && nums[i+2] - nums[i+1] == diff) {
                    b = right[i+1];
                }

                max = Math.max(max, a+b+1);
            }
        }

        return max;
    }
}
