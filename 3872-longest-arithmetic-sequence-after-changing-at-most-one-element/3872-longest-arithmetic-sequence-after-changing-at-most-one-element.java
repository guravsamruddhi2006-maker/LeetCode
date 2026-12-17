class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];   // AP run ending at i
        int[] right = new int[n];  // AP run starting at i

        left[0] = 1;
        left[1] = 2;
        int bestRun = 2;

        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
            bestRun = Math.max(bestRun, left[i]);
        }

        right[n - 1] = 1;
        right[n - 2] = 2;

        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        // Replace an element immediately before or after the best existing run.
        int ans = Math.min(n, bestRun + 1);

        // Replace an interior element.
        for (int i = 1; i < n - 1; i++) {
            long gap = (long) nums[i + 1] - nums[i - 1];

            // The replacement must be the integer average of its neighbors.
            if ((gap & 1L) != 0) {
                continue;
            }

            long d = gap / 2;
            int leftLen = 1;
            int rightLen = 1;

            if (i >= 2 && (long) nums[i - 1] - nums[i - 2] == d) {
                leftLen = left[i - 1];
            }

            if (i + 2 < n && (long) nums[i + 2] - nums[i + 1] == d) {
                rightLen = right[i + 1];
            }

            ans = Math.max(ans, leftLen + 1 + rightLen);
        }

        return ans;
    }
}