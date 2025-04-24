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
 * 解法2：做乘法
 */
class Solution {
    public String multiply(String num1, String num2) {
        return solution0(num1, num2);
    }

    /**
     * 做加法
     */
    public String solution1(String num1, String num2) {
        return null;
    }

    /**
     * 做乘法
     * 时间复杂度 O(mn)
     * 空间复杂度 O(m+n)
     * #思路
     * 定义m+n数组，一次遍历从尾到头，累加每位乘积
     * 二次遍历，每位取模并累加到前一位
     * 三次遍历，添加到字符串
     */
    public String solution2(String num1, String num2) {
        if (Objects.equals(num1, "0") || Objects.equals(num2, "0")) {
            return "0";
        }

        int m = num1.length();
        int n = num2.length();

        int[] nums = new int[m + n];
        for (int i = m - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                nums[i + j + 1] += (num1.charAt(i) - '0') * (num2.charAt(j) - '0'); // 注意这里的累加逻辑 +=
            }
        }

        for (int i = m + n - 1; i > 0; i--) {
            nums[i - 1] += nums[i] / 10;
            nums[i] = nums[i] % 10;
        }

        int begin = nums[0] == 0 ? 1 : 0;

        StringBuilder sb = new StringBuilder();
        for (int i = begin; i < m + n; i++) {
            sb.append(nums[i]);
        }
        return sb.toString();
    }

    public String solution0(String num1, String num2) {
        if (Objects.equals(num1, "0") || Objects.equals(num2, "0")) {
            return "0";
        }
        int m = num1.length();
        int n = num2.length();

        int[] nums = new int[m + n];
        for (int i = m - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                nums[i + j + 1] += (num1.charAt(i) - '0') * (num2.charAt(j) - '0');
            }
        }

        for (int i = m + n - 1; i > 0; i--) {
            nums[i - 1] += nums[i] / 10;
            nums[i] %= 10;
        }

        int begin = nums[0] == 0 ? 1 : 0;
        StringBuilder sb = new StringBuilder();
        for (int i = begin; i < m + n; i++) {
            sb.append(nums[i]);
        }
        return sb.toString();
    }
}
//leetcode submit region end(Prohibit modification and deletion)
