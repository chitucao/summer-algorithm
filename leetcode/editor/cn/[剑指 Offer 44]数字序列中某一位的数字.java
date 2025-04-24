//数字以0123456789101112131415…的格式序列化到一个字符序列中。在这个序列中，第5位（从下标0开始计数）是5，第13位是1，第19位是4，
//等等。 
//
// 请写一个函数，求任意第n位对应的数字。 
//
// 
//
// 示例 1： 
//
// 输入：n = 3
//输出：3
// 
//
// 示例 2： 
//
// 输入：n = 11
//输出：0 
//
// 
//
// 限制： 
//
// 
// 0 <= n < 2^31 
// 
//
// 注意：本题与主站 400 题相同：https://leetcode-cn.com/problems/nth-digit/ 
// Related Topics 数学 二分查找 👍 202 👎 0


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
