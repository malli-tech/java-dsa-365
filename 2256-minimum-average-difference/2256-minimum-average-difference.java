class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long total = 0;
        long sum1 = 0;
        long min = Long.MAX_VALUE;
        int index = 0;

        for(int i = 0; i < n; i++) {
            total += nums[i];
        }

        for(int i = 0; i < n; i++) {
            sum1 += nums[i];

            long sum2 = total - sum1;

            long avg1 = sum1 / (i + 1);
            long avg2 = 0;

            if(i != n - 1) {
                avg2 = sum2 / (n - i - 1);
            }

            long diff = Math.abs(avg1 - avg2);

            if(diff < min) {
                min = diff;
                index = i;
            }
        }

        return index;
    }
}