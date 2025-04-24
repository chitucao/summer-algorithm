//给你一个整数数组 nums，将 nums 中的的所有偶数元素移动到数组的前面，后跟所有奇数元素。 
//
// 返回满足此条件的 任一数组 作为答案。 
//
// 
//
// 示例 1： 
//
// 
//输入：nums = [3,1,2,4]
//输出：[2,4,3,1]
//解释：[4,2,3,1]、[2,4,1,3] 和 [4,2,1,3] 也会被视作正确答案。
// 
//
// 示例 2： 
//
// 
//输入：nums = [0]
//输出：[0]
// 
//
// 
//
// 提示： 
//
// 
// 1 <= nums.length <= 5000 
// 0 <= nums[i] <= 5000 
// 
// Related Topics 数组 双指针 排序 👍 322 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.nio.channels.Pipe;

/**
 * 解法1：两次遍历
 * 解法2：双指针+一次遍历
 * 解法3：双指针+原地交换
 */
class Solution {
    public int[] sortArrayByParity(int[] nums) {
        return solution0(nums);
    }

    /**
     * 两次遍历
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)   使用了返回值数组
     * #思路
     * 遍历第一次处理偶数、遍历第二次处理奇数
     */
    public int[] solution1(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return nums;
        }

        int n = nums.length;
        int l = 0;

        int[] ans = new int[n];

        for (int num : nums) {
            if (num % 2 == 0) {
                ans[l++] = num;
            }
        }

        for (int num : nums) {
            if (num % 2 == 1) {
                ans[l++] = num;
            }
        }

        return ans;
    }

    /**
     * 碰撞双指针（一次遍历）
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)   使用了返回值数组
     * #思路
     * 碰撞双指针，遍历原数组，左边指针存放偶数，右边存放奇数
     */
    public int[] solution2(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return nums;
        }

        int n = nums.length;
        int l = 0;
        int r = nums.length - 1;

        int[] ans = new int[n];

        for (int num : nums) {
            if (num % 2 == 0) {
                ans[l++] = num;
            } else {
                ans[r--] = num;
            }
        }

        return ans;
    }

    /**
     * 原地交换
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)   基于原数组
     * #思路
     * 碰撞双指针，两边向中心逼近，碰到左边是奇数和右边是偶数的时候交换位置
     */
    public int[] solution3(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return nums;
        }

        int l = 0;
        int r = nums.length - 1;

        while (l < r) {
            while (l < r && nums[l] % 2 == 0) {
                l++;
            }
            while (l < r && nums[r] % 2 == 1) {
                r--;
            }
            if (l < r) {
                swap(nums, l, r);
                l++;
                r--;
            }
        }

        return nums;
    }

    private void swap(int[] nums, int l, int r) {
        int temp = nums[l];
        nums[l] = nums[r];
        nums[r] = temp;
    }

    public int[] solution0(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return nums;
        }

        int n = nums.length;

        int l = 0;
        int r = n - 1;

        while (l < r) {
            while (l < r && nums[l] % 2 == 0) {
                l++;
            }

            while (l < r && nums[r] % 2 == 1) {
                r--;
            }

            if (l < r) {
                swap(nums, l, r);
                l++;
                r--;
            }
        }
        return nums;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
