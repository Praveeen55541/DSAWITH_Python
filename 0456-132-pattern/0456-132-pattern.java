import java.util.*;

class Solution {
    public boolean find132pattern(int[] nums) {

        int n = nums.length;
        if (n < 3) return false;

        int[] minLeft = new int[n];
        minLeft[0] = nums[0];

        for (int i = 1; i < n; i++) {
            minLeft[i] = Math.min(minLeft[i - 1], nums[i]);
        }

        TreeSet<Integer> rightSorted = new TreeSet<>();

        for (int j = n - 1; j >= 1; j--) {

            int peak = nums[j];
            int one = minLeft[j - 1];

            Integer value = rightSorted.lower(peak);

            if (value != null && value > one) {
                return true;
            }

            rightSorted.add(peak);
        }

        return false;
    }
}