//给你一个整数数组 nums ，请你找出数组中乘积最大的连续子数组（该子数组中至少包含一个数字），并返回该子数组所对应的乘积。
//
//
//
// 示例 1:
//
// 输入: [2,3,-2,4]
//输出: 6
//解释: 子数组 [2,3] 有最大乘积 6。
//
//
// 示例 2:
//
// 输入: [-2,0,-1]
//输出: 0
//解释: 结果不能为 2, 因为 [-2,-1] 不是子数组。
// Related Topics 数组 动态规划 👍 1400 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：动态规划
 * 解法2：滚动数组
 */
class Solution {
    public int maxProduct(int[] nums) {
        return solution2(nums);
    }

    /**
     * 动态规划
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     */
    public int solution1(int[] nums) {
        int n = nums.length;
        int[] postiveNums = new int[n];     // 最大正值数组
        int[] negativeNums = new int[n];    // 最小负值数组
        postiveNums[0] = nums[0];
        negativeNums[0] = nums[0];

        for (int i = 1; i < n; i++) {
            postiveNums[i] = Math.max(postiveNums[i - 1] * nums[i], Math.max(nums[i], negativeNums[i - 1] * nums[i]));
            negativeNums[i] = Math.min(negativeNums[i - 1] * nums[i], Math.min(nums[i], postiveNums[i - 1] * nums[i]));
        }

        int ans = nums[0];
        for (int i = 1; i < n; i++) {
            ans = Math.max(ans, postiveNums[i]);
        }
        return ans;
    }

    /**
     * 滚动数组
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     */
    public int solution2(int[] nums) {
        int n = nums.length;

        int ans = nums[0];
        int maxP = nums[0];
        int maxN = nums[0];

        for (int i = 1; i < n; i++) {
            int lastMaxP = maxP;
            int lastMaxN = maxN;
            maxP = Math.max(lastMaxP * nums[i], Math.max(nums[i], lastMaxN * nums[i]));
            maxN = Math.min(lastMaxN * nums[i], Math.min(nums[i], lastMaxP * nums[i]));
            ans = Math.max(ans, maxP);
        }
        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
