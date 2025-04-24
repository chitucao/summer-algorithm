//一只青蛙一次可以跳上1级台阶，也可以跳上2级台阶。求该青蛙跳上一个 n 级的台阶总共有多少种跳法。
//
// 答案需要取模 1e9+7（1000000007），如计算初始结果为：1000000008，请返回 1。
//
// 示例 1：
//
// 输入：n = 2
//输出：2
//
//
// 示例 2：
//
// 输入：n = 7
//输出：21
//
//
// 示例 3：
//
// 输入：n = 0
//输出：1
//
// 提示：
//
//
// 0 <= n <= 100
//
//
// 注意：本题与主站 70 题相同：https://leetcode-cn.com/problems/climbing-stairs/
//
//
// Related Topics 记忆化搜索 数学 动态规划 👍 243 👎 0


import java.util.HashMap;
import java.util.Map;

//leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int numWays(int n) {
        return solution0(n);
    }

    private static final int mod = 1000000007;


    private Map<Integer, Integer> map = new HashMap<>();

    /**
     * 递归+记忆化
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     */
    public int solution1(int n) {
        if (n == 0) {
            return 1;
        }
        if (n <= 2) {
            return n;
        }
        if (map.containsKey(n)) {
            return map.get(n);
        }
        int res = (solution1(n - 1) + solution1(n - 2)) % 1000000007;
        map.put(n, res);
        return res;
    }

    /**
     * 动态规划-滚动数组
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     */
    public int solution2(int n) {
        if (n == 0) {
            return 1;
        }

        int p = 0;
        int q = 0;
        int r = 1;
        for (int i = 1; i <= n; i++) {
            p = q;
            q = r;
            r = (p + q) % mod;
        }
        return r;
    }

    public int solution0(int n) {
        if (n == 0) {
            return 1;
        }


//        if (n <= 2) {
//            return n;
//        }
//        if (map.containsKey(n)) {
//            return map.get(n);
//        }
//        int res = (solution0(n - 1) + solution0(n - 2)) % mod;
//        map.put(n, res);
//        return res;

        int p = 0;
        int q = 0;
        int r = 1;
        for (int i = 1; i <= n; i++) {
            p = q;
            q = r;
            r = (p + q) % mod;
        }
        return r;

    }
}
//leetcode submit region end(Prohibit modification and deletion)
