//给你一个整数数组 nums 和整数 k ，返回最大和 sum ，满足存在 i < j 使得 nums[i] + nums[j] = sum 且 sum < 
//k 。如果没有满足此等式的 i,j 存在，则返回 -1 。 
//
// 
//
// 示例 1： 
//
// 
//输入：nums = [34,23,1,24,75,33,54,8], k = 60
//输出：58
//解释：
//34 和 24 相加得到 58，58 小于 60，满足题意。
// 
//
// 示例 2： 
//
// 
//输入：nums = [10,20,30], k = 15
//输出：-1
//解释：
//我们无法找到和小于 15 的两个元素。 
//
// 
//
// 提示： 
//
// 
// 1 <= nums.length <= 100 
// 1 <= nums[i] <= 1000 
// 1 <= k <= 2000 
// 
//
// Related Topics 数组 双指针 二分查找 排序 👍 90 👎 0

//leetcode submit region begin(Prohibit modification and deletion)

import java.util.Arrays;

/**
 * 解法1：暴力遍历 超时
 * 解法2：排序+二分查找
 * 解法3：二分查找
 * 解法4：计数排序
 */
class Solution {
    public int twoSumLessThanK(int[] nums, int k) {
        return solution4(nums, k);
    }

    /**
     * 排序+二分查找
     * 时间复杂度 O(nlogn)   主要是排序算法的时间复杂度
     * 空间复杂度 O(logn)
     */
    public int solution2(int[] nums, int k) {
        Arrays.sort(nums);
        int l = 0, r = nums.length - 1;
        int ans = -1;
        while (l < r) {
            if (nums[l] + nums[r] < k) {
                ans = Math.max(ans, nums[l] + nums[r]);
                l++;
            } else {
                r--;
            }
        }
        return ans;
    }

    /**
     * 计数排序
     * 时间复杂度 1000
     * 空间复杂度 1000
     */
    public int solution4(int[] nums, int k) {
        int[] count = new int[1001];
        for (int num : nums) {
            count[num]++;
        }
        int ans = -1;
        int l = 1, r = 1000;
        while (l <= r) {
            if (l + r >= k || count[r] == 0) {
                r--;
            } else {
                if (count[l] > (l < r ? 0 : 1)) {
                    ans = Math.max(ans, l + r);
                }
                l++;
            }
        }
        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
