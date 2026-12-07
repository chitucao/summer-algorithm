//给定两个以字符串形式表示的非负整数 num1 和 num2，返回 num1 和 num2 的乘积，它们的乘积也表示为字符串形式。
//
// 注意：不能使用任何内置的 BigInteger 库或直接将输入转换为整数。
//
//
//
// 示例 1:
//
//
//输入: num1 = "2", num2 = "3"
//输出: "6"
//
// 示例 2:
//
//
//输入: num1 = "123", num2 = "456"
//输出: "56088"
//
//
//
// 提示：
//
//
// 1 <= num1.length, num2.length <= 200
// num1 和 num2 只能由数字组成。
// num1 和 num2 都不包含任何前导零，除了数字0本身。
//
//
// Related Topics 数学 字符串 模拟 👍 1094 👎 0

//leetcode submit region begin(Prohibit modification and deletion)

import java.util.Objects;

/**
 * 解法1：做加法
 */
class Solution {
    public String multiply(String num1, String num2) {
        return solution1(num1, num2);
    }

    /**
     * 做加法
     * 时间复杂度 O(mn)
     * 空间复杂度 O(m+n)
     * #思路 按位相乘，个位累加到res[i+j+1]，进位加到res[i+j]
     */
    public String solution1(String num1, String num2) {
        if ("0".equals(num1) || "0".equals(num2)) {
            return "0";
        }
        int m = num1.length(), n = num2.length();
        int[] res = new int[m + n];

        // 第一遍：每一对数字相乘，直接累加到对应的位，不处理进位
        for (int i = m - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                res[i + j + 1] += (num1.charAt(i) - '0') * (num2.charAt(j) - '0');
            }
        }

        // 第二遍：从低位到高位统一进位
        for (int k = m + n - 1; k > 0; k--) {
            res[k - 1] += res[k] / 10;
            res[k] %= 10;
        }

        StringBuilder sb = new StringBuilder();
        for (int k = res[0] == 0 ? 1 : 0; k < m + n; k++) {
            sb.append(res[k]);
        }
        return sb.toString();
    }

    public String solution0(String num1, String num2) {
        if (Objects.equals(num1, "0") || Objects.equals(num2, "0")) {
            return "0";
        }

        int n1 = num1.length();
        int n2 = num2.length();

        int[] res = new int[n1 + n2];
        for (int i = n1 - 1; i >= 0; i--) {
            int a = num1.charAt(i) - '0';
            for (int j = n2 - 1; j >= 0; j--) {
                int b = num2.charAt(j) - '0';
                int sum = res[i + j + 1] + a * b; // 加上这一位已经累积的值
                res[i + j + 1] = sum % 10; // 个位留在这里
                res[i + j] += sum / 10; // 进位加到前一位
            }
        }

        StringBuilder sb = new StringBuilder();
        // 开始的位置
        int idx = res[0] == 0 ? 1 : 0;
        for (; idx < res.length; idx++) {
            sb.append(res[idx]);
        }
        return sb.toString();
    }
}
//leetcode submit region end(Prohibit modification and deletion)
