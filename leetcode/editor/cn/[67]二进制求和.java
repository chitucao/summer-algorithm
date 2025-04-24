//给你两个二进制字符串，返回它们的和（用二进制表示）。 
//
// 输入为 非空 字符串且只包含数字 1 和 0。 
//
// 
//
// 示例 1: 
//
// 输入: a = "11", b = "1"
//输出: "100" 
//
// 示例 2: 
//
// 输入: a = "1010", b = "1011"
//输出: "10101" 
//
// 
//
// 提示： 
//
// 
// 每个字符串仅由字符 '0' 或 '1' 组成。 
// 1 <= a.length, b.length <= 10^4 
// 字符串如果不是 "0" ，就都不含前导零。 
// 
// Related Topics 位运算 数学 字符串 模拟 👍 746 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：转换成十进制相加后再转换为二进制
 * 解法2：模拟进位
 */
class Solution {
    public String addBinary(String a, String b) {
        return solution2(a, b);
    }

    /**
     * 转十进制运算后再转为二进制
     * 时间复杂度 O(m+n)
     * 空间复杂度 O(1)
     * #思路
     * 1.转换成十进制运算后再转换回二进制
     * #Tip
     * 这里二进制数比较大时，可能会溢出int的大小
     */
    public String solution1(String a, String b) {
        return Integer.toBinaryString(Integer.parseInt(a, 2) + Integer.parseInt(b, 2));
    }

    /**
     * 模拟进位
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * <p>
     * #思路
     * 1.从末尾开始遍历两个元素，定义一个carry模拟两位相加，根据值进位；
     * 2.最后注意反转字符串
     */
    public String solution2(String a, String b) {
        StringBuilder sb = new StringBuilder();
        int n = Math.max(a.length(), b.length());
        int carry = 0;
        for (int i = 0; i < n; i++) {
            carry += i < a.length() ? (a.charAt(a.length() - 1 - i) - '0') : 0;
            carry += i < b.length() ? (b.charAt(b.length() - 1 - i) - '0') : 0;
            sb.append((char) (carry % 2 + '0'));
            carry /= 2;
        }
        if (carry > 0) {
            sb.append('1');
        }
        sb.reverse();
        return sb.toString();
    }

}
//leetcode submit region end(Prohibit modification and deletion)
