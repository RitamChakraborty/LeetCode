package _2769_find_the_maximum_achivable_number;

/**
 * Math: X is 2 times increment
 * Time: O(1)
 * Space: O(N)
 */
class Solution {
    public int theMaximumAchievableX(int num, int t) {
        return num + t * 2;
    }
}