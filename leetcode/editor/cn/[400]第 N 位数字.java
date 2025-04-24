//给你一个整数 n ，请你在无限的整数序列 [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, ...] 中找出并返回第 n 位上的数字。
// 
//
// 
//
// 示例 1： 
//
// 
//输入：n = 3
//输出：3
// 
//
// 示例 2： 
//
// 
//输入：n = 11
//输出：0
//解释：第 11 位数字在序列 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, ... 里是 0 ，它是 10 的一部分。
// 
//
// 
//
// 提示： 
//
// 
// 1 <= n <= 2³¹ - 1 
// 
// Related Topics 数学 二分查找 👍 301 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：数位+起始数字+当前位
 */
class Solution {
    public int findNthDigit(int n) {
        return solution1(n);
    }

    /**
     * 数位+起始数字+当前位
     * 时间复杂度 O(log(n))
     * 空间复杂度 O(1)
     */
    public int solution1(int n) {
        int digit = 1; // 数位
        long start = 1; // 起始数字
        long count = 9; // 每个数位的数字长度
        while (n > count) {
            n -= count;
            digit += 1;
            start *= 10;
            count = digit * start * 9;
        }

        // 确定数字
        long num = start + (n - 1) / digit;

        // 确定位数  这里注意char类型需要减去'0'
        return Long.toString(num).charAt((n - 1) % digit) - '0';
    }
}
//leetcode submit region end(Prohibit modification and deletion)
