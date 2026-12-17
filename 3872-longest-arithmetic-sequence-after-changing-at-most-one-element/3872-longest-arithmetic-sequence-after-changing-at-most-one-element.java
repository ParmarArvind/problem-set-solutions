
class Solution {

    class Pair {
        int first;
        int second;

        public Pair(int a, int b) {
            first = a;
            second = b;
        }
    }

    public int longestArithmetic(int[] nums) {

        int n = nums.length;
        int result = 2;

        Pair[] prefix = new Pair[n];
        Pair[] suff = new Pair[n];

        // Prefix: longest arithmetic subarray ending at i
        prefix[0] = new Pair(1, Integer.MAX_VALUE);

        for (int i = 1; i < n; i++) {

            int diff = nums[i] - nums[i - 1];

            if (i > 1 && prefix[i - 1].second == diff) {
                prefix[i] = new Pair(prefix[i - 1].first + 1, diff);
            } else {
                prefix[i] = new Pair(2, diff);
            }

            result = Math.max(result, prefix[i].first);
        }

        // Suffix: longest arithmetic subarray starting at i
        suff[n - 1] = new Pair(1, Integer.MAX_VALUE);

        for (int i = n - 2; i >= 0; i--) {

            int diff = nums[i + 1] - nums[i];

            if (i < n - 2 && suff[i + 1].second == diff) {
                suff[i] = new Pair(suff[i + 1].first + 1, diff);
            } else {
                suff[i] = new Pair(2, diff);
            }

            result = Math.max(result, suff[i].first);
        }

        // Change the first or last element
        result = Math.max(result, prefix[n - 2].first + 1);
        result = Math.max(result, suff[1].first + 1);

        // Change one middle element
        for (int i = 1; i < n - 1; i++) {

            // Case 1: Extend left side
            result = Math.max(result, prefix[i - 1].first + 1);

            // Case 2: Extend right side
            result = Math.max(result, suff[i + 1].first + 1);

            // Case 3: Combine left and right sides
            int difference = nums[i + 1] - nums[i - 1];

            // Difference must be divisible by 2
            if (difference % 2 != 0) {
                continue;
            }

            int diff = difference / 2;

            int left = 1;
            int right = 1;

            if (prefix[i - 1].second == diff) {
                left = prefix[i - 1].first;
            }

            if (suff[i + 1].second == diff) {
                right = suff[i + 1].first;
            }

            result = Math.max(result, left + 1 + right);
        }

        return Math.min(result, n);
    }
}
