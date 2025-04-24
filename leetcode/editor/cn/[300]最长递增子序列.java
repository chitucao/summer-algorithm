//给你一个整数数组 nums ，找到其中最长严格递增子序列的长度。
//
// 子序列 是由数组派生而来的序列，删除（或不删除）数组中的元素而不改变其余元素的顺序。例如，[3,6,2,7] 是数组 [0,3,1,6,2,2,7] 的子
//序列。
//
//
// 示例 1：
//
//
//输入：nums = [10,9,2,5,3,7,101,18]
//输出：4
//解释：最长递增子序列是 [2,3,7,101]，因此长度为 4 。
//
//
// 示例 2：
//
//
//输入：nums = [0,1,0,3,2,3]
//输出：4
//
//
// 示例 3：
//
//
//输入：nums = [7,7,7,7,7,7,7]
//输出：1
//
//
//
//
// 提示：
//
//
// 1 <= nums.length <= 2500
// -10⁴ <= nums[i] <= 10⁴
//
//
//
//
// 进阶：
//
//
// 你能将算法的时间复杂度降低到 O(n log(n)) 吗?
//
// Related Topics 数组 二分查找 动态规划 👍 2206 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.Arrays;

/**
 * 解法1：动态规划
 * 解法2：贪心
 *
 * @other 变种（字节） 找出数字字符串中最长的连续上升子序列（连续上升：前后两数之差为1）
 * @other 要求输出最长递增子序列路径，具体序列，字典序最小的那个  https://blog.csdn.net/qq_39412443/article/details/123949989
 */
class Solution {
    public int lengthOfLIS(int[] nums) {
        return solution0(nums);
    }

    /**
     * 动态规划
     * 时间复杂度 O(n^2)
     * 空间复杂度 O(n)
     * <p>
     * dp[i]表示以i结尾的最长上升子序列的长度；
     * 假设计算dp[i]之前，我们已经计算出dp[0...i-1]的值；
     * 转移方程 后面以一位的序列必然是从前面的序列转换而来，注意可以是相邻也可以是不相邻；
     * 只有后面的元素大于前面的元素才可以转移，否则后面的默认设置为1；
     */
    public int solution1(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        int[] dp = new int[nums.length];
        Arrays.fill(dp, 1);
        int ans = 1;
        for (int i = 1; i < nums.length; i++) {
            // 这里遍历j的所有可能位置
            for (int j = 0; j < i; j++) {
                if (nums[i] > nums[j]) {    // 只有大于才可以转移
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            ans = Math.max(ans, dp[i]);
        }
        return ans;
    }

    /**
     * 贪心+二分查找
     * 时间复杂度 O(nlog(n))
     * 空间复杂度 O(n)
     * #思路
     * 尽可能的使递增子序列上升的慢，最终d数组上每个长度对应的元素都是最小的那个；
     * 1.初始化 d[0] = nums[0]；
     * 2.如果 nums[i] > d[len]  加入到后面 d[len+1] = nums[i]；
     * 3.如果 nums[i] <= d[len]  在d数组找到比他小的第一个元素k，更新d[k+1] = nums[i]；
     */
    public int solution2(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        int n = nums.length;

        int[] d = new int[n + 1];   // n+1
        int len = 1;    // 这里取1，主要是方便计算
        d[len] = nums[0];   // 初始化第一个元素


        for (int i = 1; i < n; i++) {
            if (nums[i] > d[len]) {
                d[++len] = nums[i];
            } else {
                // 注意这里二分查找第一个比target小的元素的方法，1~len的长度
                int l = 1;
                int r = len;
                int pos = 0;    // 如果找不到第一个比nums[i]小元素，说明都比它大，要放到0+1的位置
                while (l <= r) {
                    int mid = l + ((r - l) >> 1);
                    if (nums[i] > d[mid]) {
                        pos = mid;      // 当前数字大于mid的时候，将pos设置为mid
                        l = mid + 1;
                    } else {
                        r = mid - 1;
                    }
                }
                d[pos + 1] = nums[i];
            }
        }
        return len;
    }

    public int solution0(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        int n = nums.length;
        int[] dp = new int[n];
        Arrays.fill(dp, 1);
        int ans = 1;

        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[i] > nums[j]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            ans = Math.max(ans, dp[i]);
        }
        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
