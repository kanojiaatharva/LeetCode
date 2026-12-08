import java.util.ArrayList;
import java.util.Collections;

class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }
        
        ArrayList<Integer> diffs = new ArrayList<>();
        long leftSum = 0;

        for (int i = 0; i < n; i++) {
            leftSum += nums[i];
            long rightSum = totalSum - leftSum;

            long leftAvg = leftSum / (i + 1);
            long rightAvg = (i == n - 1) ? 0 : rightSum / (n - 1 - i);

            int diff = (int) Math.abs(leftAvg - rightAvg);
            diffs.add(diff);
        }
        
        int minDiff = Collections.min(diffs);
        
        return diffs.indexOf(minDiff);
    }
}