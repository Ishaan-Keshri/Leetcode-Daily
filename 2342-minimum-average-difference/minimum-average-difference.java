
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long s = 0;

        for (int num : nums) {
            s += num;
        }

        long p = 0;
        long min = Long.MAX_VALUE;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            p += nums[i];
            s -= nums[i];

            long leftAvg = p / (i + 1);
            long rightAvg = (n - i - 1 == 0) ? 0 : s / (n - i - 1);

            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < min) {
                min = diff;
                ans = i;
            }
        }

        return ans;
    }
}
