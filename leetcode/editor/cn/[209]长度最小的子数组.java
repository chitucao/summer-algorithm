//给定一个含有 n 个正整数的数组和一个正整数 target 。
//
// 找出该数组中满足其和 ≥ target 的长度最小的 连续子数组 [numsl, numsl+1, ..., numsr-1, numsr] ，并返回其长
//度。如果不存在符合条件的子数组，返回 0 。
//
//
//
// 示例 1：
//
//
//输入：target = 7, nums = [2,3,1,2,4,3]
//输出：2
//解释：子数组 [4,3] 是该条件下的长度最小的子数组。
//
//
// 示例 2：
//
//
//输入：target = 4, nums = [1,4,4]
//输出：1
//
//
// 示例 3：
//
//
//输入：target = 11, nums = [1,1,1,1,1,1,1,1]
//输出：0
//
//
//
//
// 提示：
//
//
// 1 <= target <= 10⁹
// 1 <= nums.length <= 10⁵
// 1 <= nums[i] <= 10⁵
//
//
//
//
// 进阶：
//
//
// 如果你已经实现 O(n) 时间复杂度的解法, 请尝试设计一个 O(n log(n)) 时间复杂度的解法。
//
//
// Related Topics 数组 二分查找 前缀和 滑动窗口 👍 1689 👎 0

//leetcode submit region begin(Prohibit modification and deletion)

import java.util.Arrays;

/**
 * 解法1：两次遍历
 * 解法2：前缀和+二分查找
 * 解法3：滑动窗口 pf
 */
class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        return solution3(target, nums);
    }

    /**
     * 两次遍历
     * 时间复杂度 O(n^2)
     * 空间复杂度 O(1)
     * #提示
     * 这题这个做法会超时
     */
    public int solution1(int target, int[] nums) {
        int n = nums.length;
        int ans = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            int sum = 0;
            for (int j = i; j < n; j++) {
                sum += nums[j];
                if (sum >= target) {
                    ans = Math.min(ans, j - i + 1);
                    break;
                }
            }
        }
        return ans == Integer.MAX_VALUE ? 0 : ans;
    }

    /**
     * 前缀和+二分查找
     * 时间复杂度 O(nlogn)
     * 空间复杂度 O(n)
     * #思路
     * 因为都是正整数，所以可以使用前缀和+二分查找
     * 二分查找的函数不是很理解
     */
    public int solution2(int target, int[] nums) {
        int n = nums.length;
        int ans = Integer.MAX_VALUE;

        // 这里表示的是前i位的和，第一位是0，方便计算
        int[] sum = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            sum[i] = sum[i - 1] + nums[i - 1];
        }

        for (int i = 1; i <= n; i++) {
            int s = sum[i - 1] + target;
            int idx = Arrays.binarySearch(sum, s);
            // 这个不是很理解
            if (idx < 0) {
                idx = -idx - 1;
            }
            if (idx <= n) {
                ans = Math.min(ans, idx - i + 1);
            }
        }
        return ans == Integer.MAX_VALUE ? 0 : ans;
    }

    /**
     * 滑动窗口
     * 时间复杂度 O(n) 两个指针对只会向右移动，并且移动n
     * 空间复杂度 O(1)
     */
    public int solution3(int target, int[] nums) {
        int n = nums.length;
        int ans = Integer.MAX_VALUE;
        int start = 0;
        int end = 0;

        int sum = 0;
        // 优先移动右指针
        while (end < n) {
            sum += nums[end];
            while (sum >= target) {
                ans = Math.min(ans, end - start + 1);
                sum -= nums[start];
                start++;
            }
            end++;
        }
        return ans == Integer.MAX_VALUE ? 0 : ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
