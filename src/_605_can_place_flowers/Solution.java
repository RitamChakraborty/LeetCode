package _605_can_place_flowers;

/**
 * Array: Evaluate every flower if it can be planted
 * Time: O(N)
 * Space: O(1)
 */
class Solution {
    private boolean isPlantablePosition(int[] flowerbed, int i) {
        int n = flowerbed.length;
        boolean emptyLeft = ((i - 1) < 0) || flowerbed[i - 1] == 0;
        boolean emptyRight = ((i + 1) >= n) || flowerbed[i + 1] == 0;
        return emptyLeft && emptyRight;
    }

    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        for (int i = 0; i < flowerbed.length && n > 0; i++) {
            if (flowerbed[i] == 1) continue;

            if (isPlantablePosition(flowerbed, i)) {
                flowerbed[i] = 1;
                n--;
            }
        }

        return n == 0;
    }
}
