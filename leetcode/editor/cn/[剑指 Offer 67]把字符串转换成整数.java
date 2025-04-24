//写一个函数 StrToInt，实现把字符串转换成整数这个功能。不能使用 atoi 或者其他类似的库函数。 
//
// 
//
// 首先，该函数会根据需要丢弃无用的开头空格字符，直到寻找到第一个非空格的字符为止。 
//
// 当我们寻找到的第一个非空字符为正或者负号时，则将该符号与之后面尽可能多的连续数字组合起来，作为该整数的正负号；假如第一个非空字符是数字，则直接将其与之后连
//续的数字字符组合起来，形成整数。 
//
// 该字符串除了有效的整数部分之后也可能会存在多余的字符，这些字符可以被忽略，它们对于函数不应该造成影响。 
//
// 注意：假如该字符串中的第一个非空格字符不是一个有效整数字符、字符串为空或字符串仅包含空白字符时，则你的函数不需要进行转换。 
//
// 在任何情况下，若函数不能进行有效的转换时，请返回 0。 
//
// 说明： 
//
// 假设我们的环境只能存储 32 位大小的有符号整数，那么其数值范围为 [−2³¹, 231 − 1]。如果数值超过这个范围，请返回 INT_MAX (231
// − 1) 或 INT_MIN (−2³¹) 。 
//
// 示例 1: 
//
// 输入: "42"
//输出: 42
// 
//
// 示例 2: 
//
// 输入: "   -42"
//输出: -42
//解释: 第一个非空白字符为 '-', 它是一个负号。
//     我们尽可能将负号与后面所有连续出现的数字组合起来，最后得到 -42 。
// 
//
// 示例 3: 
//
// 输入: "4193 with words"
//输出: 4193
//解释: 转换截止于数字 '3' ，因为它的下一个字符不为数字。
// 
//
// 示例 4: 
//
// 输入: "words and 987"
//输出: 0
//解释: 第一个非空字符是 'w', 但它不是数字或正、负号。
//     因此无法执行有效的转换。 
//
// 示例 5: 
//
// 输入: "-91283472332"
//输出: -2147483648
//解释: 数字 "-91283472332" 超过 32 位有符号整数范围。 
//     因此返回 INT_MIN (−2³¹) 。
// 
//
// 
//
// 注意：本题与主站 8 题相同：https://leetcode-cn.com/problems/string-to-integer-atoi/ 
// Related Topics 字符串 👍 140 👎 0


import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Objects;

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：自动机
 * 解法2：遍历计算
 */
class Solution {
    public int strToInt(String str) {
        return solution1(str);
    }

    public int solution1(String str) {
        Automation automation = new Automation();
        for (int i = 0; i < str.length(); i++) {
            automation.get(str.charAt(i));
        }
        return (int) automation.ans * automation.sign;
    }

    private static class Automation {
        private int sign = 1;
        private long ans = 0;
        private String state = "start";

        // ' ',+/-,number,other
        private HashMap<String, String[]> table = new HashMap<>() {{
            put("start", new String[]{"start", "signed", "number", "end"});
            put("signed", new String[]{"end", "end", "number", "end"});
            put("number", new String[]{"end", "end", "number", "end"});
            put("end", new String[]{"end", "end", "end", "end"});
        }};

        public void get(char ch) {
            state = table.get(state)[getCol(ch)];
            if (Objects.equals(state, "signed")) {
                sign = ch == '+' ? 1 : -1;
            } else if (Objects.equals(state, "number")) {
                ans = ans * 10 + ch - '0';
                // 防止溢出
                ans = sign == 1 ? Math.min((long) Integer.MAX_VALUE, ans) : Math.min(-(long) Integer.MIN_VALUE, ans);
            }
        }

        private int getCol(char ch) {
            if (ch == ' ') {
                return 0;
            } else if (ch == '+' || ch == '-') {
                return 1;
            } else if (Character.isDigit(ch)) {
                return 2;
            } else {
                return 3;
            }
        }

    }

    /**
     * 遍历计算
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * #思路
     * 1.定义sign记录符号位，定义start记录初始位置；
     * 2.定义ans记录值，每次ans = ans * 10 + cur；
     * 3.定义bndry记录边界位置，bndry = 2147483647 // 10 = 214748364,边界分为两种情况
     * -a.ans > bnary
     * -b.ans = bnary && cur > 7;
     */
    public int solution2(String s) {
        s = s.trim();
        int len = s.length();
        if (s == null || s.length() == 0) {
            return 0;
        }
        char[] chars = s.toCharArray();
        int start = 1;
        int sign = 1;
        int res = 0;
        int bnary = Integer.MAX_VALUE / 10;
        if (chars[0] == '-') {
            sign = -1;
        } else if (chars[0] != '+') {
            start = 0;
        }

        for (int i = start; i < len; i++) {
            char ch = chars[i];
            if (ch < '0' || ch > '9') {
                break;
            }
            if (res > bnary || (res == bnary && ch > '7')) {
                return sign == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }
            res = res * 10 + ch - '0';
        }
        return res * sign;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
