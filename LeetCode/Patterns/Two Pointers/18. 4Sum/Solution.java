import java.util.*;

class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {

        int n = nums.length;
        List<List<Integer>> ans = new ArrayList<>();

        // Step 1: Sort the array
        Arrays.sort(nums);

        // Step 2: First element
        for (int i = 0; i < n - 3; i++) {

            // Skip duplicate elements
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            // Step 3: Second element
            for (int j = i + 1; j < n - 2; j++) {

                // Skip duplicate elements
                if (j > i + 1 && nums[j] == nums[j - 1]) {
                    continue;
                }

                // Step 4: Two pointers
                int k = j + 1;
                int l = n - 1;

                while (k < l) {

                    // Calculate sum
                    long sum = (long) nums[i] + nums[j]
                             + nums[k] + nums[l];

                    if (sum == target) {

                        // Store quadruplet
                        List<Integer> temp = Arrays.asList(
                            nums[i], nums[j], nums[k], nums[l]
                        );

                        ans.add(temp);

                        // Move both pointers
                        k++;
                        l--;

                        // Skip duplicates
                        while (k < l && nums[k] == nums[k - 1]) {
                            k++;
                        }

                        while (k < l && nums[l] == nums[l + 1]) {
                            l--;
                        }

                    } else if (sum < target) {

                        k++;

                    } else {

                        l--;
                    }
                }
            }
        }

        return ans;
    }
}