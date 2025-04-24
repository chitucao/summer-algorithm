//写一个函数，求两个整数之和，要求在函数体内不得使用 “+”、“-”、“*”、“/” 四则运算符号。 
//
// 
//
// 示例: 
//
// 输入: a = 1, b = 1
//输出: 2 
//
// 
//
// 提示： 
//
// 
// a, b 均可能是负数或 0 
// 结果不会溢出 32 位整数 
// 
// Related Topics 位运算 数学 👍 267 👎 0


//leetcode submit region begin(Prohibit modification and deletion)
/**
 * 解法1：位运算
 */
class Solution {
    public int add(int a, int b) {
        return solution1(a,b);
    }

    /**
     * 位运算
     * 时间复杂度 O(1)
     * 空间复杂度 O(1)
     */
    public int solution1(int a, int b) {
        while (b != 0) {
            int c = (a & b) << 1;
            a ^= b;
            b = c;
        }
        return a;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
