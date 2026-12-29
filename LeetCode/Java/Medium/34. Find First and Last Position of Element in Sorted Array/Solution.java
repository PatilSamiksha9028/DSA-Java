
class Solution {

    public int[] searchRange(int[] nums, int target) {

        int n = nums.length;

        int first = lowerbound(nums, n, target);

        // Check if target exists
        if (first == n || nums[first] != target) {
            return new int[]{-1, -1};
        }

        int last = upperbound(nums, n, target) - 1;

        return new int[]{first, last};
    }

    // Lower Bound
    int lowerbound(int[] nums, int n, int target) {

        int low = 0;
        int high = n;

        while (low < high) {

            int mid = low + (high - low) / 2;

            if (nums[mid] >= target) {
                high = mid;
            }
            else {
                low = mid + 1;
            }
        }

        return low;
    }

    // Upper Bound
    int upperbound(int[] nums, int n, int target) {

        int low = 0;
        int high = n;

        while (low < high) {

            int mid = low + (high - low) / 2;

            if (nums[mid] > target) {
                high = mid;
            }
            else {
                low = mid + 1;
            }
        }

        return low;
    }
}
