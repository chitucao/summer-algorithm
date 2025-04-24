//给你一个字符串 s ，逐个翻转字符串中的所有 单词 。 
//
// 单词 是由非空格字符组成的字符串。s 中使用至少一个空格将字符串中的 单词 分隔开。 
//
// 请你返回一个翻转 s 中单词顺序并用单个空格相连的字符串。 
//
// 说明： 
//
// 
// 输入字符串 s 可以在前面、后面或者单词间包含多余的空格。 
// 翻转后单词间应当仅用一个空格分隔。 
// 翻转后的字符串中不应包含额外的空格。 
// 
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
//输入：s = "  hello world  "
//输出："world hello"
//解释：输入字符串可以在前面或者后面包含多余的空格，但是翻转后的字符不能包括。
// 
//
// 示例 3： 
//
// 
//输入：s = "a good   example"
//输出："example good a"
//解释：如果两个单词间有多余的空格，将翻转后单词间的空格减少到只含一个。
// 
//
// 示例 4： 
//
// 
//输入：s = "  Bob    Loves  Alice   "
//输出："Alice Loves Bob"
// 
//
// 示例 5： 
//
// 
//输入：s = "Alice does not even like bob"
//输出："bob like even not does Alice"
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
// 进阶： 
//
// 
// 请尝试使用 O(1) 额外空间复杂度的原地解法。 
// 
// Related Topics 双指针 字符串 👍 416 👎 0


import java.util.*;

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：使用语言特性    non
 * 解法2：自行编写对应的函数
 * 解法3：双端队列
 * 解法4：双指针倒序遍历  best
 */
class Solution {
    public String reverseWords(String s) {
        return solution4(s);
    }

    /**
     * 使用语言特性
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     */
    public String solution1(String s) {
        s = s.trim();
        List<String> list = Arrays.asList(s.split("\\s+"));
        Collections.reverse(list);
        return String.join(" ", list);
    }

    /**
     * 自行编写对应的函数
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * #思路
     * 1.去掉末尾和中间多余的空格；
     * 2.对整个字符串进行翻转；
     * 3.对单个单词进行翻转（复用上面对整个单词翻转的方法）；
     */
    public String solution2(String s) {
        // 去空格（先末尾后中间）
        StringBuilder sb = trimSpaces(s);
        // 双指针整体翻转
        reverse(sb, 0, sb.length() - 1);
        // 同上，双指针单个翻转
        reverseEachWord(sb);
        return sb.toString();
    }

    private void reverseEachWord(StringBuilder sb) {
        int n = sb.length();
        int start = 0;
        int end = 0;
        while (start < n) {
            while (end < n && sb.charAt(end) != ' ') {
                end++;
            }
            reverse(sb, start, end - 1);
            start = end + 1;
            end++;
        }
    }

    private void reverse(StringBuilder sb, int left, int right) {
        while (left < right) {
            char temp = sb.charAt(left);
            sb.setCharAt(left++, sb.charAt(right));
            sb.setCharAt(right--, temp);
        }
    }

    private StringBuilder trimSpaces(String s) {
        int left = 0;
        int right = s.length() - 1;
        // 去掉首尾的空格
        while (left <= right && s.charAt(left) == ' ') {
            left++;
        }
        while (left <= right && s.charAt(right) == ' ') {
            right--;
        }

        // 去掉中间的多个空格
        StringBuilder sb = new StringBuilder();
        while (left <= right) {
            char c = s.charAt(left);
            // 是单词直接添加
            if (c != ' ') {
                sb.append(c);
                // 保证当前的拼接字串末尾是否已经包含一个空格
            } else if (sb.charAt(sb.length() - 1) != ' ') {
                sb.append(c);
            }
            left++;
        }
        return sb;
    }

    /**
     * 双端队列
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * #思路
     * 1.去掉前后的空格；
     * 2.依次从左到右拼接单词加入到队列的头部；
     * 3.从头部出队拼接成字符串；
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
        Deque<String> deque = new LinkedList<>();
        StringBuilder word = new StringBuilder();
        while (l <= r) {
            char c = s.charAt(l);
            if (c == ' ' && word.length() != 0) {
                // 头部入队
                deque.addFirst(word.toString());
                word.setLength(0);
            } else if (c != ' ') {
                word.append(c);
            }
            l++;
        }
        // 最后记得还要入队一次
        deque.addFirst(word.toString());
        return String.join(" ", deque);
    }

    /**
     * 双指针倒序遍历
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * #思路
     * 1.定义双指针i和j，从后向前遍历，初始i=j=s.length-1;
     * 2.遇到第一个空格时加入到当前单词；
     * 3.再次遇到空格时选择跳过；
     */
    public String solution4(String s) {
        s = s.trim();
        // 初始化两个指针从末尾开始
        int i = s.length() - 1;
        int j = i;
        StringBuilder res = new StringBuilder();
        while (i >= 0) {
            // 从末尾找到单词加入
            while (i >= 0 && s.charAt(i) != ' ') {
                i--;
            }
            res.append(s.substring(i + 1, j + 1) + " ");
            // 去掉多余的空格
            while (i >= 0 && s.charAt(i) == ' ') {
                i--;
            }
            j = i;
        }
        // 记得除掉末尾的空格
        return res.toString().substring(0, res.length() - 1);
    }

}
//leetcode submit region end(Prohibit modification and deletion)
