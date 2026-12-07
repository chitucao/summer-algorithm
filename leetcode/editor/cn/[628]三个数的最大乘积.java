//给你一个整型数组 nums。 
//
// 在数组中找出由三个数组成的 最大 乘积，并返回这个 最大 乘积。 
//
// 
//
// 示例 1： 
//
// 
//输入：nums = [1,2,-3]
//输出：-6
//解释：只有三个数字 1、2 和 -3，因此最大乘积是 1 * 2 * -3 = -6。 
//
// 示例 2： 
//
// 
//输入：nums = [1,2,3,4]
//输出：24
//解释：最大的乘积来自三个最大的数字：2 * 3 * 4 = 24。
// 
//
// 示例 3： 
//
// 
//输入：nums = [-1,-2,-3]
//输出：-6
//解释：只有三个数字 -1、-2 和 -3，因此最大乘积是 (-1) * (-2) * (-3) = -6。
// 
//
// 
//
// 提示： 
//
// 
// 3 <= nums.length <= 10⁴ 
// -1000 <= nums[i] <= 1000 
// 
//
// Related Topics 数组 数学 排序 👍 522 👎 0

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：排序
 * 解法2：一次遍历
 */
class Solution {
    public int maximumProduct(int[] nums) {
        return solution2(nums);
    }

    /**
     * 排序
     * 时间复杂度 O(nlogn)
     * 空间复杂度 O（logn）
     * #思路 由于负数的存在，一共有两种情况，一种是最大的两个数，一个是最小的两个负数*最大的正数
     */
    public int solution1(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        return Math.max(nums[n - 1] * nums[n - 2] * nums[n - 3], nums[0] * nums[1] * nums[n - 1]);
    }

    /**
     * 一次遍历
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     */
    public int solution2(int[] nums) {
        int max1 = Integer.MIN_VALUE, max2 = Integer.MIN_VALUE, max3 = Integer.MIN_VALUE;
        int min1 = Integer.MAX_VALUE, min2 = Integer.MAX_VALUE;

        for (int num : nums) {
            if (num > max1) {
                max3 = max2;
                max2 = max1;
                max1 = num;
            } else if (num > max2) {
                max3 = max2;
                max2 = num;
            } else if (num > max3) {
                max3 = num;
            }

            if (num < min1) {
                min2 = min1;
                min1 = num;
            } else if (num < min2) {
                min2 = num;
            }
        }

        return Math.max(max1 * max2 * max3, min1 * min2 * max1);

    }
}
//leetcode submit region end(Prohibit modification and deletion)
