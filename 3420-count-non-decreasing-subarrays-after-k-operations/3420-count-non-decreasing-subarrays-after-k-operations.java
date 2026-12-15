
import java.util.*;

class Solution {
    public long countNonDecreasingSubarrays(int[] nums, int k) {

        int n = nums.length;

        Deque<Integer> dq = new ArrayDeque<>();

        long ans = 0;
        long cost = 0;

        int r = n - 1;

        for (int l = n - 1; l >= 0; l--) {

            int x = nums[l];

            // Maintain a monotonic decreasing deque
            while (!dq.isEmpty() && nums[dq.peekLast()] <= x) {

                int s = dq.pollLast();

                int end = dq.isEmpty() ? r + 1 : dq.peekLast();

                cost += (long) (end - s) * (x - nums[s]);
            }

            dq.offerLast(l);

            // Reduce window if operations exceed k
            while (cost > k) {

                cost -= nums[dq.peekFirst()] - nums[r];

                if (dq.peekFirst() == r) {
                    dq.pollFirst();
                }

                r--;
            }

            // Count valid subarrays
            ans += r - l + 1;
        }

        return ans;
    }
}
