package _2894_divisible_non_divisible_sums_difference;


class Solution {
    public int differenceOfSums(int n, int m) {
        int num1 = 0;
        int num2 = 0;

        for (int i = 1; i <= n; i++) {
            if (i % m == 0) {
                num2 += i;
            } else {
                num1 += i;
            }
        }

        return num1 - num2;
    }
}

/**
 * Math: Apply AP formula
 * Time: O(1)
 * Space: O(1)
 */
class Solution1 {
    public int differenceOfSums(int n, int m) {
        int num1 = 0;
        int num2 = 0;

        return ((n * (n + 1)) / 2) - (n / m * (2 * m + (n / m - 1) * m));
    }
}