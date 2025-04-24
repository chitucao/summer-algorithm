//给你一个含 n 个整数的数组 nums ，其中 nums[i] 在区间 [1, n] 内。请你找出所有在 [1, n] 范围内但没有出现在 nums 中的数
//字，并以数组的形式返回结果。
//
//
//
// 示例 1：
//
//
//输入：nums = [4,3,2,7,8,2,3,1]
//输出：[5,6]
//
//
// 示例 2：
//
//
//输入：nums = [1,1]
//输出：[2]
//
//
//
//
// 提示：
//
//
// n == nums.length
// 1 <= n <= 10⁵
// 1 <= nums[i] <= n
//
//
// 进阶：你能在不使用额外空间且时间复杂度为 O(n) 的情况下解决这个问题吗? 你可以假定返回的数组不算在额外空间内。
//
// Related Topics 数组 哈希表 👍 1139 👎 0

//leetcode submit region begin(Prohibit modification and deletion)

import java.util.ArrayList;

/**
 * 解法1：原地交换（加上n）   PF
 * 解法2：原地交换（正负反转）
 */
class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        return solution1(nums);
    }

    /**
     * 原地交换（加上n）
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * # 如果数字出现过，表示该位置被占掉，可以使用+n或者负数表示被占掉
     */
    public List<Integer> solution1(int[] nums) {
        int n = nums.length;
        List<Integer> res = new ArrayList<>();

        for (int num : nums) {
            int mod = (num - 1) % n;
            nums[mod] += n;
        }

        for (int i = 0; i < n; i++) {
            if (nums[i] <= n) {
                res.add(i + 1);
            }
        }
        return res;
    }

    /**
     * 原地交换（正负反转）
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     */
    public List<Integer> solution2(int[] nums) {
        int n = nums.length;
        List<Integer> res = new ArrayList<>();

        for (int num : nums) {
            nums[Math.abs(num) - 1] = -Math.abs(nums[Math.abs(num) - 1]);
        }

        for (int i = 0; i < n; i++) {
            if (nums[i] > 0) {
                res.add(i + 1);
            }
        }
        return res;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
