//给定整数 n ，返回 所有小于非负整数 n 的质数的数量 。 
//
// 
//
// 示例 1： 
//
// 
//输入：n = 10
//输出：4
//解释：小于 10 的质数一共有 4 个, 它们是 2, 3, 5, 7 。
// 
//
// 示例 2： 
//
// 
//输入：n = 0
//输出：0
// 
//
// 示例 3： 
//
// 
//输入：n = 1
//输出：0
// 
//
// 
//
// 提示： 
//
// 
// 0 <= n <= 5 * 10⁶ 
// 
//
// Related Topics 数组 数学 枚举 数论 👍 940 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

/**
 * 解法1：枚举
 * 解法2：埃及筛
 * 解法3：线性筛  // todo
 */
class Solution {
    public int countPrimes(int n) {
        return solution2(n);
    }

    /**
     * 枚举
     * 时间复杂度  O(nsqrtn)  这里会超时
     * 空间复杂度  O(1)
     * #思路
     * 遍历2,n-1的数，对2-根号n取模，如果为0则不是质数
     */
    public int solution1(int n) {
        int count = 0;
        for (int i = 2; i < n; i++) {
            count += isPrime(i) ? 1 : 0;
        }
        return count;
    }

    // 判断是否是质数
    private boolean isPrime(int x) {
        for (int i = 2; i * i <= x; i++) {
            if (x % i == 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * 埃及筛
     * 时间复杂度  O(nloglogn)
     * 空间复杂度  O(n)
     * #思路
     * 对于所有的质数，从 x*x开始判断，每次+x，对应的倍数都是合数，遍历记录下
     */
    public int solution2(int n) {
        int ans = 0;
        int[] isPrime = new int[n];
        Arrays.fill(isPrime, 1);

        for (int i = 2; i < n; i++) {
            // 每个合数都是从质数变来的，只需要从质数开始计算就可以了
            if (isPrime[i] == 1) {  // 2也是质数
                ans++;
                if ((long) i * i < n) {
                    for (int j = i * i; j < n; j += i) {    // 这里同一个合数会被标记多次
                        isPrime[j] = 0;
                    }
                }
            }
        }
        return ans;
    }

    /**
     * 线性筛选
     * 时间复杂度  O(n)
     * 空间复杂度  O(n)
     * #思路
     * 在埃及筛的基础上，新增一个质数集合，避免了公约数重复计算的问题，例如35会被5和7算两次
     */
    public int solution3(int n) {
        List<Integer> primes = new ArrayList<>();
        int[] isPrime = new int[n];
        Arrays.fill(isPrime, 1);

        for (int i = 2; i < n; i++) {
            if (isPrime[i] == 1) {
                primes.add(i);
            }

            // 当前的数乘以所有的质数
            for (int j = 0; j < primes.size() && i * primes.get(j) < n; j++) {
                System.out.println(i + " " + primes.get(j));
                isPrime[i * primes.get(j)] = 0;
                // 保证每个合数只会被计算到一次
                if (i % primes.get(j) == 0) {
                    break;
                }
            }
        }
        return primes.size();
    }


}
//leetcode submit region end(Prohibit modification and deletion)
