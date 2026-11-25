//给你两个整数 left 和 right ，表示区间 [left, right] ，返回此区间内所有数字 按位与 的结果（包含 left 、right 端点）
//。 
//
// 
//
// 示例 1： 
//
// 
//输入：left = 5, right = 7
//输出：4
// 
//
// 示例 2： 
//
// 
//输入：left = 0, right = 0
//输出：0
// 
//
// 示例 3： 
//
// 
//输入：left = 1, right = 2147483647
//输出：0
// 
//
// 
//
// 提示： 
//
// 
// 0 <= left <= right <= 2³¹ - 1 
// 
//
// Related Topics 位运算 👍 602 👎 0

//leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int rangeBitwiseAnd(int left, int right) {
        return solution2(left, right);
    }

    /**
     * 一起右移
     * 时间复杂度 O(logn)  右移的次数
     * 空间复杂度 O(1)
     */
    public int solution1(int left, int right) {
        int shift = 0;
        // 先统一右移，找到公共前缀
        while (left < right) {
            left >>= 1;
            right >>= 1;
            shift++;
        }
        // 然后恢复，找到公共前缀的大小
        return left << shift;
    }

    /**
    * Brian Kernighan，抹掉 right 的最低位 1
    * 时间复杂度 O(logn)  右移的次数
    * 空间复杂度 O(1)
    */
    public int solution2(int left, int right) {
        while (left < right) {
            // n & (n - 1) 会把 n 最低位的 1 变成 0。不断抹掉 right 的最低位 1，直到它不大于 left
            right &= right - 1;
        }
        return right;
    }

}
//leetcode submit region end(Prohibit modification and deletion)
