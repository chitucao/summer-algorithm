//给定两个字符串形式的非负整数 num1 和num2 ，计算它们的和并同样以字符串形式返回。
//
// 你不能使用任何內建的用于处理大整数的库（比如 BigInteger）， 也不能直接将输入的字符串转换为整数形式。
//
//
//
// 示例 1：
//
//
//输入：num1 = "11", num2 = "123"
//输出："134"
//
//
// 示例 2：
//
//
//输入：num1 = "456", num2 = "77"
//输出："533"
//
//
// 示例 3：
//
//
//输入：num1 = "0", num2 = "0"
//输出："0"
//
//
//
//
//
//
// 提示：
//
//
// 1 <= num1.length, num2.length <= 10⁴
// num1 和num2 都只包含数字 0-9
// num1 和num2 都不包含任何前导零
//
// Related Topics 数学 字符串 模拟 👍 505 👎 0

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：模拟
 */
class Solution {
    public String addStrings(String num1, String num2) {
        return solution0(num1, num2);
    }

    /**
     * 模拟
     * 时间复杂度 O(n)
     * 空间复杂度 O(n) 支持可变字符串编程语言这里是O(1)
     * #思路
     * 从后向前累加，取模，注意进位，最后反转字符串
     */
    public String solution1(String num1, String num2) {
        StringBuilder res = new StringBuilder();
        int n = Math.max(num1.length(), num2.length());

        // 进位
        int carry = 0;
        for (int i = 0; i < n; i++) {
            carry += i < num1.length() ? (num1.charAt(num1.length() - i - 1) - '0') : 0;
            carry += i < num2.length() ? (num2.charAt(num2.length() - i - 1) - '0') : 0;
            res.append(carry % 10);
            // 判断下一次进位
            carry = carry / 10;
        }

        if (carry > 0) {
            res.append("1");
        }
        return res.reverse().toString();
    }

    public String solution0(String num1, String num2) {
        StringBuilder sb = new StringBuilder();
        int n1 = num1.length();
        int n2 = num2.length();
        int n = Math.max(n1, n2);
        int carry = 0;
        for (int i = 0; i < n; i++) {
            carry += i < n1 ? num1.charAt(n1 - 1 - i) - '0' : 0;
            carry += i < n2 ? num2.charAt(n2 - 1 - i) - '0' : 0;
            sb.append(carry % 10);
            carry /= 10;
        }
        if (carry > 0) {
            sb.append("1");
        }
        return sb.reverse().toString();
    }
}
//leetcode submit region end(Prohibit modification and deletion)
