class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] a = new int[n - k + 1];
        int max = Integer.MIN_VALUE;

        for (int i = 0; i <= n - k; i++) {

            if (i % k == 0) {

                max = Integer.MIN_VALUE;

                for (int j = i + k - 1; j >= i; j--) {

                    max = Math.max(max, nums[j]);

                    if (j < a.length) {
                        a[j] = max;
                    }
                }

                max = Integer.MIN_VALUE;
            }

            max = Math.max(max, nums[i + k - 1]);

            a[i] = Math.max(a[i], max);
        }

        return a;
    }
}