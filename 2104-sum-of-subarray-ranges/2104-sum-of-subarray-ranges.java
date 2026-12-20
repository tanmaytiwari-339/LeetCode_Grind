class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long ans = 0;
        for(int i = 0; i < n; i++){
            long min = Long.MAX_VALUE;
            long max = Long.MIN_VALUE;
            for(int j = i ; j < n; j++){
                if((long) nums[j] < min) min = (long) nums[j];
                if((long) nums[j] > max) max = (long) nums[j];
                ans += max - min;

            }

        }
        return ans;

        
    }
}