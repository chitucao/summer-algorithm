//给两个整数数组 nums1 和 nums2 ，返回 两个数组中 公共的 、长度最长的子数组的长度 。 
//
// 
//
// 示例 1： 
//
// 
//输入：nums1 = [1,2,3,2,1], nums2 = [3,2,1,4,7]
//输出：3
//解释：长度最长的公共子数组是 [3,2,1] 。
// 
//
// 示例 2： 
//
// 
//输入：nums1 = [0,0,0,0,0], nums2 = [0,0,0,0,0]
//输出：5
// 
//
// 
//
// 提示： 
//
// 
// 1 <= nums1.length, nums2.length <= 1000 
// 0 <= nums1[i], nums2[i] <= 100 
// 
// Related Topics 数组 二分查找 动态规划 滑动窗口 哈希函数 滚动哈希 👍 650 👎 0

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：二维dp
 * 解法2：一维压缩dp
 * 解法3：滑动对齐
 * 解法4：二分+滚动哈希 todo
 */
class Solution {
    public int findLength(int[] nums1, int[] nums2) {
        return solution3(nums1, nums2);
    }

    /**
     * 二维dp
     * 时间复杂度 O(mn)
     * 空间复杂度 O(mn)
     * #思路
     * dp[i][j] 表示：以 nums1[i-1] 和 nums2[j-1] 结尾的最长公共子数组的长度。
     *
     * 子数组必须连续，所以：
     *
     * 两个结尾元素相等：dp[i][j] = dp[i-1][j-1] + 1，在前一对的公共部分后面再接上一个。
     * 不相等：dp[i][j] = 0，以这两个位置结尾不可能有公共子数组，连续性断了。
     *
     * 用示例 1 看表里的一部分。nums1 = [1,2,3,2,1]，nums2 = [3,2,1,4,7]：
     *
     *
     *             nums2:  3   2   1   4   7
     * nums1:  1           0   0   1   0   0
     *         2           0   1   0   0   0
     *         3           1   0   0   0   0
     *         2           0   2   0   0   0     ← 3,2 和 3,2 连上了
     *         1           0   0   3   0   0     ← 3,2,1，长度 3
     */
    public int solution1(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;
        int ans = 0;

        // 多开一行一列，省掉 i-1、j-1 的越界判断
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (nums1[i - 1] == nums2[j - 1]) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                    ans = Math.max(ans, dp[i][j]);
                }
            }
        }
        return ans;
    }

    /**
    * 二维dp
    * 时间复杂度 O(mn)
    * 空间复杂度 O(n)
    * #思路
    * 其实就是用了对角线，可以从右向左来压缩
    */
    public int solution2(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;
        int ans = 0;

        int[] dp = new int[n + 1];

        for (int i = 1; i <= m; i++) {
            for (int j = n; j >= 1; j--) {
                // j 要倒序：计算 dp[j] 时需要的 dp[j-1] 必须还是上一行的值。正序的话，dp[j-1] 已经被这一行覆盖了。
                if (nums1[i - 1] == nums2[j - 1]) {
                    dp[j] = dp[j - 1] + 1;
                    ans = Math.max(ans, dp[j]);
                } else {
                    // 不相等时要显式写 dp[j] = 0：二维时这一格本来就是 0；一维时 dp[j] 里还留着上一行的值，必须手动清零。
                    dp[j] = 0;
                }
            }
        }
        return ans;
    }

    /**
     * 滑动对齐
     * 时间复杂度 O(mn)
     * 空间复杂度 O(1)
     * #思路 枚举所有错开对齐的方式
     */
    public int solution3(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;
        int ans = 0;
        for (int i = 0; i < m; i++) {
            ans = Math.max(ans, maxLen(nums1, i, nums2, 0, Math.min(m - i, n)));
        }
        for (int j = 0; j < n; j++) {
            ans = Math.max(ans, maxLen(nums1, 0, nums2, j, Math.min(m, n - j)));
        }
        return ans;
    }

    private int maxLen(int[] nums1, int i, int[] nums2, int j, int len) {
        int ans = 0;
        int count = 0;
        for (int k = 0; k < len; k++) {
            if (nums1[i + k] == nums2[j + k]) {
                count++;
                ans = Math.max(ans, count);
            } else {
                count = 0;
            }
        }
        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
