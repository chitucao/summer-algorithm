//假设你正在爬楼梯。需要 n 阶你才能到达楼顶。
//
// 每次你可以爬 1 或 2 个台阶。你有多少种不同的方法可以爬到楼顶呢？
//
// 注意：给定 n 是一个正整数。
//
// 示例 1：
//
// 输入： 2
//输出： 2
//解释： 有两种方法可以爬到楼顶。
//1.  1 阶 + 1 阶
//2.  2 阶
//
// 示例 2：
//
// 输入： 3
//输出： 3
//解释： 有三种方法可以爬到楼顶。
//1.  1 阶 + 1 阶 + 1 阶
//2.  1 阶 + 2 阶
//3.  2 阶 + 1 阶
//
// Related Topics 记忆化搜索 数学 动态规划 👍 1954 👎 0

import java.util.Map;
import java.util.HashMap;
import java.util.TreeMap;

/**
 * 解法1：递归+记忆化
 * 解法2：DP 滚动数组
 * 解法3：矩阵快速幂
 * 解法4：通项公式
 */
//leetcode submit region begin(Prohibit modification and deletion)
class Solution {

    public int climbStairs(int n) {
        return solution0(n);
    }

    /**
     * 递归
     * 时间复杂度
     * <li>不做记忆优化操作 O(2^n)
     * <li>做记忆优化操作 O(n)
     * 空间复杂度 O(n)
     * <p>
     * #思路
     * 任何一个台阶都是通过1步或者2步这两种情况过来的 即f(n) = f(n-1)+f(n-2)
     * #优化
     * 可以增加一个hashMap做记忆优化
     */
    private Map<Integer, Integer> solvedMap = new HashMap<>();

    public int solution1(int n) {
        if (n == 1) {
            return 1;
        }
        if (n == 2) {
            return 2;
        }

        // 这里可以用一个map避免重复计算
        if (solvedMap.containsKey(n)) {
            return solvedMap.get(n);
        }

        int ret = solution1(n - 1) + solution1(n - 2);
        solvedMap.put(n, ret);
        return ret;
    }

    /**
     * 动态规划（滚动数组1）
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * #思路
     * 滚动数组思想 f(1) = 1，f(2) = 2
     * 这里对比斐波那契数就是从1开始滚动
     * #思路
     * 注意边界条件
     * 遍历：[1,n]
     * p = F(0)
     * q = F(0)
     * r = F(1)
     */
    public int solution21(int n) {
        if (n == 0) {
            return 0;
        }

        int p = 0;
        int q = 0;
        int r = 1;
        for (int i = 1; i <= n; i++) {
            p = q;
            q = r;
            r = q + p;
        }
        return r;
    }

    /**
     * 动态规划（滚动数组2）
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * 同上
     */
    public int solution22(int n) {
        // 这里n从1到n
        if (n <= 2) {
            return n;
        }

        int pre = 0;
        int cur = 1;
        int next;
        for (int i = 1; i <= n; i++) {
            next = pre + cur;
            pre = cur;
            cur = next;
        }
        return cur;
    }

    /**
     * 通项公式
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * 这里的幂次对比斐波那契数由n变成了n+1;
     */
    public int solution4(int n) {
        double sqrt5 = Math.sqrt(5);
        double numerator = Math.pow((1 + sqrt5) / 2, n + 1) - Math.pow((1 - sqrt5) / 2, n + 1);
        return (int) Math.round(numerator / sqrt5);
    }


    HashMap<Integer, Integer> map0 = new HashMap<>();

    public int solution0(int n) {
        if (n <= 2) {
            return n;
        }

        int p = 0;
        int q = 0;
        int r = 1;

        for (int i = 1; i <= n; i++) {
            p = q;
            q = r;
            r = p + q;
        }
        return r;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
