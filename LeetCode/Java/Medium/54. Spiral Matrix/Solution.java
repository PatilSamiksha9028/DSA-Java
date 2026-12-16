import java.util.*;

class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {

        // Step 1: Create an ArrayList to store the answer
        List<Integer> ans = new ArrayList<>();

        // Step 2: Find rows and columns
        int n = matrix.length;
        int m = matrix[0].length;

        // Step 3: Initialize four boundaries
        int top = 0;
        int bottom = n - 1;
        int left = 0;
        int right = m - 1;

        // Step 4: Traverse while boundaries are valid
        while (top <= bottom && left <= right) {

            // Step 5: Left to Right
            for (int i = left; i <= right; i++) {
                ans.add(matrix[top][i]);
            }
            top++;

            // Step 6: Top to Bottom
            for (int i = top; i <= bottom; i++) {
                ans.add(matrix[i][right]);
            }
            right--;

            // Step 7: Right to Left
            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    ans.add(matrix[bottom][i]);
                }
                bottom--;
            }

            // Step 8: Bottom to Top
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    ans.add(matrix[i][left]);
                }
                left++;
            }
        }

        // Step 9: Return the answer
        return ans;
    }
}