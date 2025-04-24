//斐波那契数 （通常用 F(n) 表示）形成的序列称为 斐波那契数列 。该数列由 0 和 1 开始，后面的每一项数字都是前面两项数字的和。也就是：
//
//
//F(0) = 0，F(1) = 1
//F(n) = F(n - 1) + F(n - 2)，其中 n > 1
//
//
// 给定 n ，请计算 F(n) 。
//
//
//
// 示例 1：
//
//
//输入：n = 2
//输出：1
//解释：F(2) = F(1) + F(0) = 1 + 0 = 1
//
//
// 示例 2：
//
//
//输入：n = 3
//输出：2
//解释：F(3) = F(2) + F(1) = 1 + 1 = 2
//
//
// 示例 3：
//
//
//输入：n = 4
//输出：3
//解释：F(4) = F(3) + F(2) = 2 + 1 = 3
//
//
//
//
// 提示：
//
//
// 0 <= n <= 30
//
// Related Topics 递归 记忆化搜索 数学 动态规划 👍 422 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.Map;
import java.util.HashMap;

/**
 * 解法1：递归+记忆化
 * 解法2：DP 滚动数组 PF2
 * 解法3：矩阵快次幂
 * 解法4：通项公式 PF1
 */
class Solution {
    public int fib(int n) {
        return solution0(n);
    }

    /**
     * 递归+记忆化
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     */
    private Map<Integer, Integer> cache = new HashMap<>();

    public int solution1(int n) {
        if (n < 2) {
            return n;
        }
        if (cache.containsKey(n)) {
            return cache.get(n);
        }
        int sum = solution1(n - 1) + solution1(n - 2);
        cache.put(n, sum);
        return sum;
    }

    /**
     * 滚动数组
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * #思路
     * 注意边界条件
     * 遍历：[2,n]
     * p = F(0)
     * q = F(0)
     * r = F(1)
     */
    public int solution2(int n) {
        // 这里n从0到n-1
        if (n < 2) {
            return n;
        }

        int p = 0;
        int q = 0;
        int r = 1;

        // 从F(2) 到 F(n)
        for (int i = 2; i <= n; i++) {
            p = q;
            q = r;
            r = p + q;
        }
        return r;
    }

    /**
     * 通项公式
     * 时间复杂度 O(1)
     * 空间复杂度 O(1)
     * <p>
     * 公式
     * doc/leetcode509 斐波那契数 通项公式.png
     * 二次方程求解  https://jingyan.baidu.com/article/8065f87fe145332331249897.html
     */
    public int solution4(int n) {
        double sqrt5 = Math.sqrt(5);
        double numerator = Math.pow((1 + sqrt5) / 2, n) - Math.pow((1 - sqrt5) / 2, n);
        return (int) Math.round(numerator / sqrt5);
    }

    public int solution0(int n) {
        if (n < 2) {
            return n;
        }

        int p = 0;
        int q = 0;
        int r = 1;

        for (int i = 2; i <= n; i++) {
            p = q;
            q = r;
            r = p + q;
        }
        return r;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
