//请你来实现一个 myAtoi(string s) 函数，使其能将字符串转换成一个 32 位有符号整数（类似 C/C++ 中的 atoi 函数）。
//
// 函数 myAtoi(string s) 的算法如下：
//
//
// 读入字符串并丢弃无用的前导空格
// 检查下一个字符（假设还未到字符末尾）为正还是负号，读取该字符（如果有）。 确定最终结果是负数还是正数。 如果两者都不存在，则假定结果为正。
// 读入下一个字符，直到到达下一个非数字字符或到达输入的结尾。字符串的其余部分将被忽略。
// 将前面步骤读入的这些数字转换为整数（即，"123" -> 123， "0032" -> 32）。如果没有读入数字，则整数为 0 。必要时更改符号（从步骤
//2 开始）。
// 如果整数数超过 32 位有符号整数范围 [−2³¹, 231 − 1] ，需要截断这个整数，使其保持在这个范围内。具体来说，小于 −2³¹ 的整数应该被固
//定为 −2³¹ ，大于 231 − 1 的整数应该被固定为 231 − 1 。
// 返回整数作为最终结果。
//
//
// 注意：
//
//
// 本题中的空白字符只包括空格字符 ' ' 。
// 除前导空格或数字后的其余字符串外，请勿忽略 任何其他字符。
//
//
//
//
// 示例 1：
//
//
//输入：s = "42"
//输出：42
//解释：加粗的字符串为已经读入的字符，插入符号是当前读取的字符。
//第 1 步："42"（当前没有读入字符，因为没有前导空格）
//         ^
//第 2 步："42"（当前没有读入字符，因为这里不存在 '-' 或者 '+'）
//         ^
//第 3 步："42"（读入 "42"）
//           ^
//解析得到整数 42 。
//由于 "42" 在范围 [-2³¹, 2³¹ - 1] 内，最终结果为 42 。
//
// 示例 2：
//
//
//输入：s = "   -42"
//输出：-42
//解释：
//第 1 步："   -42"（读入前导空格，但忽视掉）
//            ^
//第 2 步："   -42"（读入 '-' 字符，所以结果应该是负数）
//             ^
//第 3 步："   -42"（读入 "42"）
//               ^
//解析得到整数 -42 。
//由于 "-42" 在范围 [-2³¹, 2³¹ - 1] 内，最终结果为 -42 。
//
//
// 示例 3：
//
//
//输入：s = "4193 with words"
//输出：4193
//解释：
//第 1 步："4193 with words"（当前没有读入字符，因为没有前导空格）
//         ^
//第 2 步："4193 with words"（当前没有读入字符，因为这里不存在 '-' 或者 '+'）
//         ^
//第 3 步："4193 with words"（读入 "4193"；由于下一个字符不是一个数字，所以读入停止）
//             ^
//解析得到整数 4193 。
//由于 "4193" 在范围 [-2³¹, 2³¹ - 1] 内，最终结果为 4193 。
//
//
// 示例 4：
//
//
//输入：s = "words and 987"
//输出：0
//解释：
//第 1 步："words and 987"（当前没有读入字符，因为没有前导空格）
//         ^
//第 2 步："words and 987"（当前没有读入字符，因为这里不存在 '-' 或者 '+'）
//         ^
//第 3 步："words and 987"（由于当前字符 'w' 不是一个数字，所以读入停止）
//         ^
//解析得到整数 0 ，因为没有读入任何数字。
//由于 0 在范围 [-2³¹, 2³¹ - 1] 内，最终结果为 0 。
//
// 示例 5：
//
//
//输入：s = "-91283472332"
//输出：-2147483648
//解释：
//第 1 步："-91283472332"（当前没有读入字符，因为没有前导空格）
//         ^
//第 2 步："-91283472332"（读入 '-' 字符，所以结果应该是负数）
//          ^
//第 3 步："-91283472332"（读入 "91283472332"）
//                     ^
//解析得到整数 -91283472332 。
//由于 -91283472332 小于范围 [-2³¹, 2³¹ - 1] 的下界，最终结果被截断为 -2³¹ = -2147483648 。
//
//
//
// 提示：
//
//
// 0 <= s.length <= 200
// s 由英文字母（大写和小写）、数字（0-9）、' '、'+'、'-' 和 '.' 组成
//
// Related Topics 字符串 👍 1286 👎 0


import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * 解法1：自动机
 * 解法2：遍历计算
 */
//leetcode submit region begin(Prohibit modification and deletion)
class Solution {

    public int myAtoi(String s) {
        return solution1(s);
    }

    /**
     * 自动机
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     */
    public int solution1(String str) {
        Automation automation = new Automation();
        for (int i = 0; i < str.length(); i++) {
            automation.get(str.charAt(i));
        }
        return (int) automation.ans * automation.sign;
    }

    private static class Automation {
        private int sign = 1; // 注意这里要给与默认值
        private long ans = 0;
        private String state = "start";

        // ' ',+/-,number,other
        // key表示当前状态，value表示遇到上面四种情况的转移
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
        if (chars[0] == '-') {      // 负数开始
            sign = -1;
        } else if (chars[0] != '+') {   // 不是+号，调整start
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


    public int solution0(String s) {
        Automation0 automation = new Automation0();
        for (char ch : s.toCharArray()) {
            automation.get(ch);
        }
        return (int) (automation.sign * automation.num);
    }

    class Automation0 {
        long num = 0;
        int sign = 1;

        String state = "start";
        HashMap<String, String[]> map = new HashMap<>() {{
            put("start", new String[]{"start", "sign", "num", "end"});
            put("sign", new String[]{"end", "end", "num", "end"});
            put("num", new String[]{"end", "end", "num", "end"});
            put("end", new String[]{"end", "end", "end", "end"});
        }};

        public void get(char ch) {
            state = map.get(state)[getCol(ch)];
            if (Objects.equals(state, "sign")) {
                sign = ch == '1' ? 1 : -1;
            } else if (Objects.equals(state, "num")) {
                num = num * 10 + ch - '0';
                num = sign == 1 ? Math.min((long) Integer.MAX_VALUE, num) : Math.min(-(long) Integer.MIN_VALUE, num);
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

}
//leetcode submit region end(Prohibit modification and deletion)
