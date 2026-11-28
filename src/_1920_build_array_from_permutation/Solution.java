package _1920_build_array_from_permutation;

/**
 * Math: Cache the reference value with a multiplier
 * Time: O(N)
 * Space: O(1)
 */
class Solution1 {
    public int[] buildArray(int[] nums) {
        int n = nums.length;
        int base10 = 0;
        int temp = n;

        while (temp != 0) {
            temp /= 10;
            base10++;
        }

        int multiplier = 1;

        for (int i = 0; i < base10; i++) {
            multiplier *= 10;
        }

        for (int i = 0; i < n; i++) {
            int num = nums[i] + 1;
            int refNum = nums[num - 1];

            if (refNum > n) {
                refNum %= multiplier;
            } else {
                refNum++;
            }

            nums[i] = refNum * multiplier + num;
        }

        for (int i = 0; i < nums.length; i++) {
            nums[i] /= multiplier;
            nums[i]--;
        }

        return nums;
    }
}

/**
 * Recursion: Cache the reference value while computing the future operations
 * Time: O(N)
 * Space: O(N)
 */
class Solution {
    private void build(int[] nums, int index) {
        if (index < nums.length) {
            int ref = nums[nums[index]];
            build(nums, index + 1);
            nums[index] = ref;
        }
    }

    public int[] buildArray(int[] nums) {
        build(nums, 0);
        return nums;
    }
}