//给定整数 n 和 k，返回 [1, n] 中字典序第 k 小的数字。
//
//
//
// 示例 1:
//
//
//输入: n = 13, k = 2
//输出: 10
//解释: 字典序的排列是 [1, 10, 11, 12, 13, 2, 3, 4, 5, 6, 7, 8, 9]，所以第二小的数字是 10。
//
//
// 示例 2:
//
//
//输入: n = 1, k = 1
//输出: 1
//
//
//
//
// 提示:
//
//
// 1 <= k <= n <= 10⁹
//
//
// Related Topics 字典树 👍 545 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：字典树前序遍历
 */
class Solution {
    public int findKthNumber(int n, int k) {
        return solution1(n, k);
    }

    /**
     * 字典树前序遍历
     * 时间复杂度 O(log^2n)
     * 空间复杂度 O(1)
     */
    public int solution1(int n, int k) {
        int cur = 1;
        k--;
        while (k > 0) {
            int steps = getSteps(cur, n);
            if (steps <= k) {
                k -= steps;
                cur++;
            } else {
                k -= 1;
                cur = cur * 10;
            }
        }
        return cur;
    }

    // 注意这里的n、l、r都是long类型
    private int getSteps(int cur, long n) {
        int steps = 0;
        long l = cur;
        long r = cur;
        while (l <= n) {
            steps += Math.min(r, n) - l + 1;
            l = l * 10;
            r = r * 10 + 9;
        }
        return steps;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
