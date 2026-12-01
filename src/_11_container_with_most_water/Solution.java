package _11_container_with_most_water;

/**
 * Greedy & Two Pointers: Maximize the current volume and be greedy about the next height, and shift left or right
 * pointers accordingly
 * Time: O(N)
 * Space: O(1)
 */
class Solution {
    public int maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int max = 0;

        while (left < right) {
            int leftVal = height[left];
            int rightVal = height[right];
            int currentHeight = Integer.min(leftVal, rightVal);
            int currentVolume = currentHeight * (right - left);

            max = Integer.max(max, currentVolume);

            // Skip the heights that will not help to maximise the voluem
            while (left < right && height[left] <= currentHeight) left++;
            while (left < right && height[right] <= currentHeight) right--;
        }

        return max;
    }
}