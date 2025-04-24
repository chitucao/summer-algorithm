//写一个函数，输入 n ，求斐波那契（Fibonacci）数列的第 n 项（即 F(N)）。斐波那契数列的定义如下：
//
//
//F(0) = 0,   F(1) = 1
//F(N) = F(N - 1) + F(N - 2), 其中 N > 1.
//
// 斐波那契数列由 0 和 1 开始，之后的斐波那契数就是由之前的两数相加而得出。
//
// 答案需要取模 1e9+7（1000000007），如计算初始结果为：1000000008，请返回 1。
//
//
//
// 示例 1：
//
//
//输入：n = 2
//输出：1
//
//
// 示例 2：
//
//
//输入：n = 5
//输出：5
//
//
//
//
// 提示：
//
//
// 0 <= n <= 100
//
// Related Topics 记忆化搜索 数学 动态规划 👍 261 👎 0


import java.util.HashMap;
import java.util.Map;

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：递归+记忆化
 * 解法2：滚动数组
 * 解法3：矩阵快次幂
 * 解法4：数学公式
 */
class Solution {
    public int fib(int n) {
        return solution2(n);
    }

    /**
     * 递归+记忆化
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     */
    private static Map<Integer, Integer> map = new HashMap<>();

    public int solution1(int n) {
        int mod = 1000000007;
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        if (map.containsKey(n)) {
            return map.get(n);
        }
        int result = (solution1(n - 1) + solution1(n - 2)) % mod;
        map.put(n, result);
        return result;
    }

    /**
     * 动态规划-滚动数组
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     */
    public int solution2(int n) {
        int mod = 1000000007;
        if (n < 2) {
            return n;
        }
        int p = 0;
        int q = 0;
        int r = 1;

        for (int i = 2; i <= n; i++) {
            p = q;
            q = r;
            r = (p + q) % mod;
        }

        return r;
    }

    // todo 矩阵快次幂

    public int solution0(int n) {
        int mod = 1000000007;
        if (n < 2) {
            return n;
        }
        int p = 0;
        int q = 0;
        int r = 1;
        for (int i = 2; i <= n; i++) {
            p = q;
            q = r;
            r = (p + q) % mod;
        }
        return r;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
