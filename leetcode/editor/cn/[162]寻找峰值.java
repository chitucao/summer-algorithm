//峰值元素是指其值严格大于左右相邻值的元素。
//
// 给你一个整数数组 nums，找到峰值元素并返回其索引。数组可能包含多个峰值，在这种情况下，返回 任何一个峰值 所在位置即可。
//
// 你可以假设 nums[-1] = nums[n] = -∞ 。
//
// 你必须实现时间复杂度为 O(log n) 的算法来解决此问题。
//
//
//
// 示例 1：
//
//
//输入：nums = [1,2,3,1]
//输出：2
//解释：3 是峰值元素，你的函数应该返回其索引 2。
//
// 示例 2：
//
//
//输入：nums = [1,2,1,3,5,6,4]
//输出：1 或 5
//解释：你的函数可以返回索引 1，其峰值元素为 2；
//     或者返回索引 5， 其峰值元素为 6。
//
//
//
//
// 提示：
//
//
// 1 <= nums.length <= 1000
// -2³¹ <= nums[i] <= 2³¹ - 1
// 对于所有有效的 i 都有 nums[i] != nums[i + 1]
//
// Related Topics 数组 二分查找 👍 736 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：寻找最大值 O(n)
 * 解法2：二分查找
 *
 * 类似852
 */
class Solution {
    public int findPeakElement(int[] nums) {
        return solution0(nums);
    }

    /**
     * 寻找最大值
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * #思路
     * 1.因为没有重复元素，所以最大值左右元素一定小于它；
     */
    public int solution1(int[] nums) {
        int idx = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > nums[idx]) {
                idx = i;
            }
        }
        return idx;
    }

    /**
     * 二分查找
     * 时间复杂度 O(log(n))
     * 空间复杂度 O(1)
     * #思路
     * 上坡一定有波峰，下坡不一定有
     * <p>
     * 左右不对称，偏向左找
     * <p>
     * #注意点
     * 1.循环条件l < r
     * 2.判断条件 nums[mid] > nums[mid+1] r = mid
     * 3.返回值 r
     */
    public int solution2(int[] nums) {
        int l = 0;
        int r = nums.length - 1;

        while (l < r) { // 这里<是因为下面默认是返回r位置的元素，同时保证必须两个元素才能进入循环，防止下面mid+1的空指针问题
            int mid = l + ((r - l) >> 1);
            if (nums[mid] > nums[mid + 1]) {    // 下坡
                r = mid;
            } else {
                l = mid + 1;
            }
        }

        // l == r
        return r;
    }

    public int solution0(int[] nums) {
        int l = 0;
        int r = nums.length - 1;
        while (l < r) {
            int mid = l + (r - l) / 2;
            if (nums[mid] > nums[mid + 1]) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return r;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
