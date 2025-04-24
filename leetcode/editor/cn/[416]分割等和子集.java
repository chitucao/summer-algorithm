//给你一个 只包含正整数 的 非空 数组 nums 。请你判断是否可以将这个数组分割成两个子集，使得两个子集的元素和相等。 
//
// 
//
// 示例 1： 
//
// 
//输入：nums = [1,5,11,5]
//输出：true
//解释：数组可以分割成 [1, 5, 5] 和 [11] 。 
//
// 示例 2： 
//
// 
//输入：nums = [1,2,3,5]
//输出：false
//解释：数组不能分割成两个元素和相等的子集。
// 
//
// 
//
// 提示： 
//
// 
// 1 <= nums.length <= 200 
// 1 <= nums[i] <= 100 
// 
//
// Related Topics 数组 动态规划 👍 1536 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：二维动态规划
 * 解法2：一维动态规划
 */
class Solution {
    public boolean canPartition(int[] nums) {
        return solution2(nums);
    }

    /**
     * 动态规划 二维
     * 时间复杂度 O(n * target)  分别遍历所有元素，然后求对应的组合
     * 空间复杂度 O(n * target)
     */
    public boolean solution1(int[] nums) {
        int n = nums.length;
        // 校验1. 长度不够1
        if (n < 2) {
            return false;
        }

        int sum = 0;
        int maxNum = 0;
        for (int i = 0; i < n; i++) {
            sum += nums[i];
            maxNum = Math.max(maxNum, nums[i]);
        }

        // 校验2：不能拆成两份
        if (sum % 2 != 0) {
            return false;
        }

        // 校验3：最大值大于target平均
        int target = sum / 2;
        if (maxNum > target) {
            return false;
        }

        // 动态规划方程，表示从i个元素中，能不能找到和为target的组合
        boolean[][] dp = new boolean[n][target + 1];    // 注意是target+1，因为值最大时target

        // 初始化1 无论多少个元素，都不选和为target
        for (int i = 0; i < n; i++) {
            dp[i][0] = true;
        }

        // 初始化2 选取第一个元素 (上面已经包含了不选取第一个元素的情况)
        dp[0][nums[0]] = true;

        for (int i = 1; i < n; i++) {
            int num = nums[i];
            for (int j = 1; j <= target; j++) { // 这里的j至少是1，0的情况上面已经初始化了
                if (j >= num) {
                    dp[i][j] = dp[i - 1][j] || dp[i - 1][j - num];  // 分别对应选取当前元素和不选取的情况
                } else {
                    dp[i][j] = dp[i - 1][j];    // 这里不能选取o
                }
            }
        }
        return dp[n - 1][target];
    }

    /**
     * 动态规划 一维
     * 时间复杂度 O(n * target)
     * 空间复杂度 O(target)
     * <p>
     * #思路
     * 可以发现在计算 dp 的过程中，每一行的 dp 值都只与上一行的 dp 值有关，
     * 因此只需要一个一维数组即可将空间复杂度降到 O(target)。
     * 且需要注意的是第二层的循环我们需要从大到小计算，因为如果我们从小到大更新 dp 值，
     * 那么在计算 dp[j] 值的时候，dp[j−nums[i]] 已经是被更新过的状态，不再是上一行的 dp 值。
     */
    public boolean solution2(int[] nums) {
        int n = nums.length;
        if (n < 2) {
            return false;
        }

        int sum = 0;
        int max = 0;
        for (int i = 0; i < n; i++) {
            sum += nums[i];
            max = Math.max(max, nums[i]);
        }

        if (sum % 2 != 0) {
            return false;
        }
        int target = sum / 2;
        if (max > target) {
            return false;
        }

        boolean[] dp = new boolean[target + 1];
        dp[0] = true;   // 注意初始化

        for (int i = 0; i < n; i++) {
            int num = nums[i];
            for (int j = target; j >= num; j--) {
                dp[j] |= dp[j - num];
            }
        }

        return dp[target];
    }
}
//leetcode submit region end(Prohibit modification and deletion)
