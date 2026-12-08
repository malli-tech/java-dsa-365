class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long max = Long.MAX_VALUE;
        int in = 0;

        long total = 0;
        long sum1 = 0;

        for(int i = 0; i < n; i++){
            total += nums[i];
        }

        for(int i = 0; i < n; i++){

            sum1 += nums[i];
            long sum2 = total - sum1;

            int count1 = i + 1;
            int count2 = n - i - 1;

            long avg1 = sum1 / count1;
            long avg2 = count2 == 0 ? 0 : sum2 / count2;

            long diff = Math.abs(avg1 - avg2);

            if(diff < max){
                max = diff;
                in = i;
            }
        }

        return in;
    }
}