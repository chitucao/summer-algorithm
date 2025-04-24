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
        return solution1(num1, num2);
    }

    /**
     * 模拟
     * 时间复杂度 O(n)
     * 空间复杂度 O(1) 注意这里StringBuilder的字符串拼接的空间复杂度为O(n)
     * <p>
     * #思路
     * 将字符串从后向前遍历，计算每个位置的元素和，最后注意判断最后一个位置相加是否大于10，则需要加上1；
     * 最后反转字符串；
     * 遍历的长度为两个字符串中长度较长的那个，维护一个carry变量记录每个位置的相加和；
     */
    public String solution1(String num1, String num2) {
        int len1 = num1.length() - 1;
        int len2 = num2.length() - 1;

        StringBuilder sb = new StringBuilder();
        int carry = 0;
        while (len1 >= 0 || len2 >= 0) {
            int n1 = len1 >= 0 ? num1.charAt(len1--) - '0' : 0;
            int n2 = len2 >= 0 ? num2.charAt(len2--) - '0' : 0;
            int sum = n1 + n2 + carry;
            sb.append(sum % 10);
            carry = sum / 10;
        }
        if (carry > 0) {
            sb.append(1);
        }
        return sb.reverse().toString();
    }

    public String solution0(String num1, String num2) {
        StringBuilder res = new StringBuilder();
        int n = Math.max(num1.length(), num2.length());

        int carry = 0;
        for (int i = 0; i < n; i++) {
            carry += i < num1.length() ? (num1.charAt(num1.length() - i - 1) - '0') : 0;
            carry += i < num2.length() ? (num2.charAt(num2.length() - i - 1) - '0') : 0;
            res.append((char) (carry % 10 + '0'));
            carry = carry / 10;
        }

        if (carry > 0) {
            res.append("1");
        }
        return res.reverse().toString();
    }
}
//leetcode submit region end(Prohibit modification and deletion)
