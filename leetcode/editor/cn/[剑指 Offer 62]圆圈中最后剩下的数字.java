//0,1,···,n-1这n个数字排成一个圆圈，从数字0开始，每次从这个圆圈里删除第m个数字（删除后从下一个数字开始计数）。求出这个圆圈里剩下的最后一个数字。
// 
//
// 例如，0、1、2、3、4这5个数字组成一个圆圈，从数字0开始每次删除第3个数字，则删除的前4个数字依次是2、0、4、1，因此最后剩下的数字是3。 
//
// 
//
// 示例 1： 
//
// 
//输入: n = 5, m = 3
//输出: 3
// 
//
// 示例 2： 
//
// 
//输入: n = 10, m = 17
//输出: 2
// 
//
// 
//
// 限制： 
//
// 
// 1 <= n <= 10^5 
// 1 <= m <= 10^6 
// 
// Related Topics 递归 数学 👍 531 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：数学+递归
 * 解法2：数学+迭代
 */
class Solution {
    public int lastRemaining(int n, int m) {
        return solution2(n, m);
    }

    /**
     * 数学+递归
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * #思路
     * 1.约瑟夫环问题；
     */
    public int solution1(int n, int m) {
        if (n == 1) {
            return 0;
        }
        return (solution1(n - 1, m) + m) % n;
    }

    /**
     * 数学+迭代
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     */
    public int solution2(int n, int m) {
        int f = 0;
        for (int i = 2; i <= n; i++) {
            f = (m + f) % i;
        }
        return f;
    }

}
//leetcode submit region end(Prohibit modification and deletion)
