
class Solution {
    public void sortColors(int[] nums) {

        int cnt0 = 0;
        int cnt1 = 0;
        int cnt2 = 0;

        // Step 1: Count 0s, 1s and 2s
        for (int i = 0; i < nums.length; i++) {

            if (nums[i] == 0) {
                cnt0++;
            }
            else if (nums[i] == 1) {
                cnt1++;
            }
            else {
                cnt2++;
            }
        }

        // Step 2: Fill 0s
        for (int i = 0; i < cnt0; i++) {
            nums[i] = 0;
        }

        // Step 3: Fill 1s
        for (int i = cnt0; i < cnt0 + cnt1; i++) {
            nums[i] = 1;
        }

        // Step 4: Fill 2s
        for (int i = cnt0 + cnt1; i < nums.length; i++) {
            nums[i] = 2;
        }
    }
}
