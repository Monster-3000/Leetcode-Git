class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Step 1: Mark existing bulb coverage
        for (int i = 0; i < n; i++) {
            int v = lights[i];

            if (v > 0) {
                int from = Math.max(0, i - v);
                int to = Math.min(n, i + v + 1);

                diff[from]++;
                diff[to]--;
            }
        }

        // Step 2: Find uncovered consecutive positions
        int coverage = 0;
        int count = 0;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            coverage += diff[i];

            if (coverage == 0) {
                count++;
            } else {
                // Step 3: Install minimum additional bulbs
                ans += (count + 2) / 3;
                count = 0;
            }
        }

        // Handle uncovered positions at the end
        ans += (count + 2) / 3;

        return ans;
    }
}