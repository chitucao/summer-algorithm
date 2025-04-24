//给你一个整数 n ，对于 0 <= i <= n 中的每个 i ，计算其二进制表示中 1 的个数 ，返回一个长度为 n + 1 的数组 ans 作为答案。 
//
//
// 
//
// 
// 
// 示例 1： 
//
// 
//输入：n = 2
//输出：[0,1,1]
//解释：
//0 --> 0
//1 --> 1
//2 --> 10
// 
//
// 示例 2： 
//
// 
//输入：n = 5
//输出：[0,1,1,2,1,2]
//解释：
//0 --> 0
//1 --> 1
//2 --> 10
//3 --> 11
//4 --> 100
//5 --> 101
// 
//
// 
//
// 提示： 
//
// 
// 0 <= n <= 10⁵ 
// 
//
// 
//
// 进阶： 
//
// 
// 很容易就能实现时间复杂度为 O(n log n) 的解决方案，你可以在线性时间复杂度 O(n) 内用一趟扫描解决此问题吗？ 
// 你能不使用任何内置函数解决此问题吗？（如，C++ 中的 __builtin_popcount ） 
// 
// 
// 
// Related Topics 位运算 动态规划 👍 895 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：Brian Kernighan算法
 * 解法2：动态规划-最高有效位
 * 解法3：动态规划-最低有效位
 * 解法4：动态规划-最低设置位
 */
class Solution {
    public int[] countBits(int n) {
        return solution4(n);
    }

    /**
     * Brian Kernighan算法
     * 时间复杂度 O(nlog(n))  countOne的复杂度不会超过log(n)
     * 空间复杂度 O(1)
     * <p>
     * #思路
     * 1.n和n-1的与运算会将最后一位变成0，重复操作，判断>0的次数可以统计总次数；
     */
    public int[] solution1(int n) {
        int[] res = new int[n + 1];
        for (int i = 0; i <= n; i++) {
            res[i] = countOne(i);
        }
        return res;
    }

    private int countOne(int num) {
        int count = 0;
        while (num > 0) {
            num &= (num - 1);
            count++;
        }
        return count;
    }

    /**
     * 动态规划-最高有效位
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * <p>
     * #思路
     * 1.i比i-highBit的一比特数多1，bits[i] = bits[i-highBit]+1;
     * 2.需要维护一个highBit的变量；
     */
    public int[] solution2(int n) {
        int[] bits = new int[n + 1];
//        bits[0] = 0;
        int highBit = 0;
        for (int i = 1; i <= n; i++) {
            if ((i & (i - 1)) == 0) {
                highBit = i;
            }
            bits[i] = bits[i - highBit] + 1;
        }
        return bits;
    }

    /**
     * 动态规划-最低有效位
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * <p>
     * #思路
     * 1.整体右移一位减少1/2，并且根据最后一位是否为1也就是奇数或者偶数会存在不同的结果；
     * 2.bits[i] = bits[i/2] + i%2  = bits[i >> 1] + (i&1)
     */
    public int[] solution3(int n) {
        int[] bits = new int[n + 1];
//        bits[0] = 0;
        for (int i = 1; i <= n; i++) {
            bits[i] = bits[i >> 1] + (i & 1);
        }
        return bits;
    }

    /**
     * 动态规划-最低设置位
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * <p>
     * #思路
     * 1.i&(i-1)会将最低的1变成0，最低的那个1称之为最低设置位；
     * 2.满足结论 bits[i] = bits[i & (i-1)]+1;
     */
    public int[] solution4(int n) {
        int[] bits = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            bits[i] = bits[i & (i - 1)] + 1;
        }
        return bits;
    }
    
}
//leetcode submit region end(Prohibit modification and deletion)
