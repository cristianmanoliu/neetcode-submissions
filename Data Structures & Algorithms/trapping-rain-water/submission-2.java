/**
 * LeetCode 42 – Trapping Rain Water
 * Two‑pointer approach, O(n) time and O(1) extra space.
 */
public class Solution {

    /**
     * Returns the total amount of trapped rain water.
     *
     * @param height array of bar heights (non‑negative integers)
     * @return accumulated water units
     */
    public int trap(int[] height) {

        // Nothing to do if the terrain is too short.
        if (height == null || height.length < 3) {
            return 0;
        }

        int left  = 0;                   // left pointer
        int right = height.length - 1;   // right pointer
        int leftMax  = 0;                // highest bar seen so far from the left
        int rightMax = 0;                // highest bar seen so far from the right
        int water = 0;                   // accumulated trapped water

        while (left < right) {
            if (height[left] <= height[right]) {
                leftMax = Math.max(leftMax, height[left]);
                water  += leftMax - height[left];
                left++;
            } else {
                rightMax = Math.max(rightMax, height[right]);
                water   += rightMax - height[right];
                right--;
            }
        }
        return water;
    }
}
