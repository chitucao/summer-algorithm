//给定一个字符串
// s ，你需要反转字符串中每个单词的字符顺序，同时仍保留空格和单词的初始顺序。
//
//
//
// 示例 1：
//
//
//输入：s = "Let's take LeetCode contest"
//输出："s'teL ekat edoCteeL tsetnoc"
//
//
// 示例 2:
//
//
//输入： s = "God Ding"
//输出："doG gniD"
//
//
//
//
// 提示：
//
//
// 1 <= s.length <= 5 * 10⁴
//
// s 包含可打印的 ASCII 字符。
//
// s 不包含任何开头或结尾空格。
//
// s 里 至少 有一个词。
//
// s 中的所有单词都用一个空格隔开。
//
//
// Related Topics 双指针 字符串 👍 511 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：使用额外空间
 * 解法2：原地交换
 */
class Solution {
    public String reverseWords(String s) {
        return solution0(s);
    }

    /**
     * 使用额外空间
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     */
    public String solution1(String s) {
        StringBuilder sb = new StringBuilder();
        int n = s.length();
        int i = 0;
        while (i < n) {
            int start = i;
            while (i < n && s.charAt(i) != ' ') {
                i++;
            }
            for (int p = start; p < i; p++) {   // 注意这里是小于i，在i的位置为空格
                sb.append(s.charAt(start + i - 1 - p));
            }
            while (i < n && s.charAt(i) == ' ') {
                i++;
                sb.append(" ");
            }
        }
        return sb.toString();
    }

    /**
     * 原地交换
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)   这里用到了临时的char数组，但是在C语言中可以达到O(1)
     * #思路
     * 局部反转，有点类似于滑动窗口
     */
    public String solution2(String s) {
        int n = s.length();
        int i = 0;
        char[] charArr = s.toCharArray();
        while (i < n) {

            int start = i;
            while (i < n && s.charAt(i) != ' ') {
                i++;
            }

            int l = start;
            int r = i - 1;
            while (l < r) {
                char temp = charArr[l];
                charArr[l] = charArr[r];
                charArr[r] = temp;
                l++;
                r--;
            }

            while (i < n && s.charAt(i) == ' ') {
                i++;
            }
        }
        return new String(charArr);
    }

    public String solution0(String s) {
        int n = s.length();
        int i = 0;
        char[] arr = s.toCharArray();
        while (i < n) {
            int start = i;

            while (i < n && arr[i] != ' ') {
                i++;
            }

            int l = start;
            int r = i - 1;
            while (l < r) {
                char temp = arr[l];
                arr[l] = arr[r];
                arr[r] = temp;
                l++;
                r--;
            }

            while (i < n && arr[i] == ' ') {
                i++;
            }
        }
        return new String(arr);
    }
}
//leetcode submit region end(Prohibit modification and deletion)
