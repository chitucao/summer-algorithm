//给定一个非负整数数组 nums， nums 中一半整数是 奇数 ，一半整数是 偶数 。
//
// 对数组进行排序，以便当 nums[i] 为奇数时，i 也是 奇数 ；当 nums[i] 为偶数时， i 也是 偶数 。
//
// 你可以返回 任何满足上述条件的数组作为答案 。
//
//
//
// 示例 1：
//
//
//输入：nums = [4,2,5,7]
//输出：[4,5,2,7]
//解释：[4,7,2,5]，[2,5,4,7]，[2,7,4,5] 也会被接受。
//
//
// 示例 2：
//
//
//输入：nums = [2,3]
//输出：[2,3]
//
//
//
//
// 提示：
//
//
// 2 <= nums.length <= 2 * 10⁴
// nums.length 是偶数
// nums 中一半是偶数
// 0 <= nums[i] <= 1000
//
//
//
//
// 进阶：可以不使用额外空间解决问题吗？
// Related Topics 数组 双指针 排序 👍 245 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.Scanner;

/**
 * 解法1：两次遍历
 * 解法2：双指针+原地交换
 */
class Solution {
    public int[] sortArrayByParityII(int[] nums) {
        return solution0(nums);
    }

    /**
     * 两次遍历
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)   结果新建了一个数组
     */
    public int[] solution1(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return nums;
        }

        int n = nums.length;
        int[] ans = new int[n];

        int i = 0;
        for (int num : nums) {
            if (num % 2 == 0) {
                ans[i] = num;
                i += 2;
            }
        }

        int j = 1;
        for (int num : nums) {
            if (num % 2 == 1) {
                ans[j] = num;
                j += 2;
            }
        }

        return ans;
    }

    /**
     * 双指针+原地交换
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * #思路
     * 顺序双指针，先移动偶数指针，如果碰到第一个奇数，移动奇数指针，奇数指针碰到偶数的时候将两个位置交换；
     */
    public int[] solution2(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return nums;
        }

        int n = nums.length;
        int j = 1;
        for (int i = 0; i < n; i += 2) {
            if (nums[i] % 2 == 1) {
                while (nums[j] % 2 == 1) {
                    j += 2;
                }
                swap(nums, i, j);
            }
        }

        return nums;
    }

    private void swap(int[] nums, int p, int q) {
        int temp = nums[p];
        nums[p] = nums[q];
        nums[q] = temp;
    }

    public int[] solution0(int[] nums) {
        if (nums == null || nums.length == 0) {
            return nums;
        }
        int n = nums.length;
        int j = 1;
        for (int i = 0; i < n; i += 2) {
            if (nums[i] % 2 == 1) {
                while (nums[j] % 2 == 1) {
                    j += 2;
                }
                swap(nums, i, j);
            }
        }
        return nums;
    }

}
//leetcode submit region end(Prohibit modification and deletion)
