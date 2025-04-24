//给你一个字符串 s ，颠倒字符串中 单词 的顺序。 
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
//解释：颠倒后的字符串中不能存在前导空格和尾随空格。
// 
//
// 示例 3： 
//
// 
//输入：s = "a good   example"
//输出："example good a"
//解释：如果两个单词间有多余的空格，颠倒后的字符串需要将单词间的空格减少到仅有一个。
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
// Related Topics 双指针 字符串 👍 507 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.*;

/**
 * 解法1：使用java库函数
 * 解法2：自己编写函数
 * 解法3：双端队列（栈） PF
 * <p>
 * #Plus
 * 牛客BM83 字符串变形 https://www.nowcoder.com/practice/c3120c1c1bc44ad986259c0cf0f0b80e
 * 解法1：双端队列（栈）plus1
 */
class Solution {
    public String reverseWords(String s) {
        return solution3(s);
    }

    /**
     * 使用java库函数
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     */
    public String solution1(String s) {
        s = s.trim();
        String[] split = s.split("\\s+");
        List<String> list = Arrays.asList(split);
        Collections.reverse(list);
        return String.join(" ", list);
    }

    /**
     * 自己编写函数
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * #思路
     * 1.去除字符串首尾和中间多余的空格；
     * 2.将整个字符串反转；
     * 3.遍历整个字符串，从前到后，将当个单词反转 （使用双指针，先找到末尾索引（对应空格），然后反转一段）；
     */
    public String solution2(String s) {
        // 去除多余空格
        StringBuilder sb = trimSpaces(s);

        // 反转字符串
        reverseStr(sb, 0, sb.length() - 1);

        // 反转字符串的每个单词
        reverseEachWord(sb);

        return sb.toString();
    }

    private StringBuilder trimSpaces(String s) {
        int l = 0;
        int r = s.length() - 1;
        while (l <= r && s.charAt(l) == ' ') {
            l++;
        }

        while (l <= r && s.charAt(r) == ' ') {
            r--;
        }

        StringBuilder sb = new StringBuilder();
        while (l <= r) {
            char ch = s.charAt(l);
            if (ch != ' ') {
                sb.append(ch);
            } else if (sb.charAt(sb.length() - 1) != ' ') {  // 允许当前字符串末尾最多有一个空格
                sb.append(ch);
            }
            l++;
        }
        return sb;
    }

    private void reverseStr(StringBuilder sb, int l, int r) {
        while (l < r) {
            char temp = sb.charAt(l);
            sb.setCharAt(l, sb.charAt(r));
            sb.setCharAt(r, temp);
            l++;
            r--;
        }
    }

    private void reverseEachWord(StringBuilder sb) {
        int n = sb.length();
        int start = 0;
        int end = 0;
        while (start < n) {
            // 找到一段字符串的末尾，这时end对应空字符串的位置
            // 另一种情况， end < n 也有可能时字符串的最后一段
            while (end < n && sb.charAt(end) != ' ') {
                ++end;
            }
            // 反转一段
            reverseStr(sb, start, end - 1);

            // 进入下一段
            start = end + 1;
            end = start;
        }
    }

    /**
     * 双端队列（栈）
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * #思路
     * 1.去掉前后空格
     * 2.从前向后遍历字符串每一段，在队列头部加入，形成反转的效果；
     */
    public String solution3(String s) {
        // 去掉前后空格
        int l = 0;
        int r = s.length() - 1;
        while (l <= r && s.charAt(l) == ' ') {  // 注意这里等于，一个元素为空格的时候也需要消除
            l++;
        }
        while (l <= r && s.charAt(r) == ' ') {
            r--;
        }

        Deque<String> deque = new LinkedList<>();
        StringBuilder word = new StringBuilder();
        while (l <= r) {
            // 加入一段字符串
            if (word.length() > 0 && s.charAt(l) == ' ') {
                deque.addFirst(word.toString());
                word.setLength(0);  // 重置当前字符串的长度
            } else if (s.charAt(l) != ' ') {
                word.append(s.charAt(l));
//                word.append(transfer(s.charAt(l)));
            }
            l++;
        }
        deque.addFirst(word.toString());
        return String.join(" ", deque);
    }

    // 转换大小写
    private char transfer(char ch) {
        if (ch >= 'a' && ch <= 'z') {
            return (char) (ch - 'a' + 'A');
        } else {
            return (char) (ch - 'A' + 'a');
        }
    }

    /**
     * 双端队列（栈）
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * #思路
     * 注意这里不需要去掉多余的空字符串
     */
    public String plus1(String s) {
        int l = 0;
        int r = s.length() - 1;
        Deque<String> deque = new LinkedList<>();
        StringBuilder word = new StringBuilder();
        while (l <= r) {
            char ch = s.charAt(l);
            if (ch == ' ') {
                deque.addFirst(word.toString());
                word.setLength(0);  // 重置当前字符串的长度
            } else {
                if (ch >= 'a' && ch <= 'z') {
                    ch = (char) (ch - 'a' + 'A');
                } else {
                    ch = (char) (ch - 'A' + 'a');
                }
                word.append(ch);
            }
            l++;
        }
        deque.addFirst(word.toString());
        return String.join(" ", deque);
    }
}
//leetcode submit region end(Prohibit modification and deletion)
