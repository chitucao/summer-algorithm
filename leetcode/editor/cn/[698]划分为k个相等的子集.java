//给定一个整数数组 nums 和一个正整数 k，找出是否有可能把这个数组分成 k 个非空子集，其总和都相等。 
//
// 
//
// 示例 1： 
//
// 
//输入： nums = [4, 3, 2, 3, 5, 2, 1], k = 4
//输出： True
//说明： 有可能将其分成 4 个子集（5），（1,4），（2,3），（2,3）等于总和。 
//
// 示例 2: 
//
// 
//输入: nums = [1,2,3,4], k = 3
//输出: false 
//
// 
//
// 提示： 
//
// 
// 1 <= k <= len(nums) <= 16 
// 0 < nums[i] < 10000 
// 每个元素的频率在 [1,4] 范围内 
// 
//
// Related Topics 位运算 记忆化搜索 数组 动态规划 回溯 状态压缩 👍 864 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.Arrays;

/**
 * 状态压缩+记忆化搜索
 */
class Solution {
    public boolean canPartitionKSubsets(int[] nums, int k) {
        return solution1(nums, k);
    }

    int[] nums;
    int n;

    int per;
    boolean[] dp;

    public boolean solution1(int[] nums, int k) {
        this.nums = nums;
        this.n = nums.length;

        // 1.不能整除可以直接返回
        int sum = Arrays.stream(nums).sum();
        if (sum % k != 0) {
            return false;
        }

        this.per = sum / k;

        // 2.最大的数大于平均值，直接返回
        Arrays.sort(nums);
        if (nums[n - 1] > per) {
            return false;
        }

        // 用数字来记录已经选择数字的状态，一共2^n种
        dp = new boolean[1 << n];
        // 一开始每个位置都是可以选择的
        Arrays.fill(dp, true);
        // 一开始的数字状态是n个1，累加元素是0
        return dfs((1 << n) - 1, 0);
    }

    private boolean dfs(int s, int p) {
        // 所有数字都选择完，成功
        if (s == 0) {
            return true;
        }

        // 当前状态无法继续下去了，直接返回
        if (!dp[s]) {
            return false;
        }

        dp[s] = false;  // 这里表示该状态进入了选择，被选择过了

        // 从所有的位置中选择
        for (int i = 0; i < n; i++) {
            // 当前选择的值大于平均值，没必要进行下去了
            if (nums[i] + p > per) {
                break;
            }

            // 选择一个未被选择的元素
            if (((s >> i) & 1) != 0) {
                // 第一个参数，表示该位置被选了 1^1 = 0
                if (dfs(s ^ (1 << i), (p + nums[i]) % per)) {
                    return true;
                }
            }
        }

        return false;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
