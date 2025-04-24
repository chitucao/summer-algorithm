//给你一个字符串 s ，请你反转字符串中 单词 的顺序。
//
// 单词 是由非空格字符组成的字符串。s 中使用至少一个空格将字符串中的 单词 分隔开。
//
// 返回 单词 顺序颠倒且 单词 之间用单个空格连接的结果字符串。
//
// 注意：输入字符串 s中可能会存在前导空格、尾随空格或者单词间的多个空格。返回的结果字符串中，单词间应当仅用单个空格分隔，且不包含任何额外的空格。
//
//
//
// 示例 1：
//
//
//输入：s = "the sky is blue"
//输出："blue is sky the"
//
//
// 示例 2：
//
//
//输入：s = "  hello world  "
//输出："world hello"
//解释：反转后的字符串中不能存在前导空格和尾随空格。
//
//
// 示例 3：
//
//
//输入：s = "a good   example"
//输出："example good a"
//解释：如果两个单词间有多余的空格，反转后的字符串需要将单词间的空格减少到仅有一个。
//
//
//
//
// 提示：
//
//
// 1 <= s.length <= 10⁴
// s 包含英文大小写字母、数字和空格 ' '
// s 中 至少存在一个 单词
//
//
//
//
//
//
//
// 进阶：如果字符串在你使用的编程语言中是一种可变数据类型，请尝试使用 O(1) 额外空间复杂度的 原地 解法。
//
// Related Topics 双指针 字符串 👍 856 👎 0

//leetcode submit region begin(Prohibit modification and deletion)

import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.LinkedList;

/**
 * 解法1：java api NT
 * 解法2：编写对应函数 PF
 * 解法3：双端队列
 */
class Solution {
    public String reverseWords(String s) {
        return solution3(s);
    }

    /**
     * 使用java api
     */
    public String solution1(String s) {
        s = s.trim();
        List<String> wordList = Arrays.asList(s.split("\\s+"));
        Collections.reverse(wordList);
        return String.join(" ", wordList);
    }

    /**
     * 编写对应函数
     * 时间复杂度 O(n)
     * 空间复杂度 O(n) 这里主要是StringBuilder的空间复杂度，C语言可以为0
     */
    public String solution2(String s) {
        // 去掉空格
        StringBuilder sb = trimSpaces(s);

        // 翻转整个字符串
        reverse(sb, 0, sb.length() - 1);

        // 翻转每个单词
        reverseEachWord(sb);

        return sb.toString();
    }

    private StringBuilder trimSpaces(String s) {
        int n = s.length();

        int l = 0;
        int r = s.length() - 1;

        // 注意这里是<=
        while (l <= r && s.charAt(l) == ' ') {
            l++;
        }

        while (l <= r && s.charAt(r) == ' ') {
            r--;
        }

        StringBuilder sb = new StringBuilder();
        while (l <= r) {
            char c = s.charAt(l);
            if (c != ' ' || sb.charAt(sb.length() - 1) != ' ') {
                sb.append(c);
            }
            ++l;
        }
        return sb;
    }

    private void reverseEachWord(StringBuilder sb) {
        int n = sb.length();

        int start = 0, end = 0;
        while (start < n) {
            while (end < n && sb.charAt(end) != ' ') {
                end++;
            }

            reverse(sb, start, end - 1);

            start = end + 1;
            end = start;
        }
    }

    private void reverse(StringBuilder sb, int l, int r) {
        while (l < r) {
            char temp = sb.charAt(l);
            sb.setCharAt(l++, sb.charAt(r));
            sb.setCharAt(r--, temp);
        }
    }

    /**
     * 双端队列
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     *
     * # 双端队列，从队列头部插入，或者可以用栈
     */
    public String solution3(String s) {
        int l = 0;
        int r = s.length() - 1;

        while (l <= r && s.charAt(l) == ' ') {
            l++;
        }

        while (l <= r && s.charAt(r) == ' ') {
            r--;
        }

        Deque<String> d = new LinkedList<>();
        StringBuilder word = new StringBuilder();

        while (l <= r) {
            char c = s.charAt(l);
            if (c != ' ') {
                word.append(c);
            } else if (c == ' ' && word.length() != 0) {
                d.addFirst(word.toString());
                word.setLength(0);
            }
            l++;
        }
        d.addFirst(word.toString());
        return String.join(" ", d);
    }

}
//leetcode submit region end(Prohibit modification and deletion)
