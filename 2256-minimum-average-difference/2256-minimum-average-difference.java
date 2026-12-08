class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long total = 0;
        for (int num : nums) {
            total += num;
        }

        long leftSum = 0;
        long min = Long.MAX_VALUE;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            leftSum += nums[i];

            long rightSum = total - leftSum;

            long avg1 = leftSum / (i + 1);
            long avg2 = (i == n - 1) ? 0 : rightSum / (n - i - 1);

            long diff = Math.abs(avg1 - avg2);

            if (diff < min) {
                min = diff;
                ans = i;
            }
        }

        return ans;
    }
}