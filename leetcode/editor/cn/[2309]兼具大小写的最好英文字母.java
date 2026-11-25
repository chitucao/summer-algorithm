//给你一个由英文字母组成的字符串 s ，请你找出并返回 s 中的 最好 英文字母。返回的字母必须为大写形式。如果不存在满足条件的字母，则返回一个空字符串。 
//
// 最好 英文字母的大写和小写形式必须 都 在 s 中出现。 
//
// 英文字母 b 比另一个英文字母 a 更好 的前提是：英文字母表中，b 在 a 之 后 出现。 
//
// 
//
// 示例 1： 
//
// 
//输入：s = "lEeTcOdE"
//输出："E"
//解释：
//字母 'E' 是唯一一个大写和小写形式都出现的字母。 
//
// 示例 2： 
//
// 
//输入：s = "arRAzFif"
//输出："R"
//解释：
//字母 'R' 是大写和小写形式都出现的最好英文字母。
//注意 'A' 和 'F' 的大写和小写形式也都出现了，但是 'R' 比 'F' 和 'A' 更好。
// 
//
// 示例 3： 
//
// 
//输入：s = "AbCdEfGhIjK"
//输出：""
//解释：
//不存在大写和小写形式都出现的字母。
// 
//
// 
//
// 提示： 
//
// 
// 1 <= s.length <= 1000 
// s 由小写和大写英文字母组成 
// 
//
// Related Topics 哈希表 字符串 枚举 👍 40 👎 0

/**
 * 解法1：哈希集合
 * 解法2：位运算  PF
 */
//leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public String greatestLetter(String s) {
        return solution2(s);
    }

    /**
     * 哈希集合
     * 时间复杂度 O(n)   两次遍历
     * 空间复杂度 O(n)
     */
    public String solution1(String s) {
        HashSet<Character> set = new HashSet();
        for (char ch : s.toCharArray()) {
            set.add(ch);
        }
        for (int i = 25; i >= 0; i--) {
            if (set.contains((char) ('a' + i)) && set.contains((char) ('A' + i))) {
                return String.valueOf((char) ('A' + i));
            }
        }
        return "";
    }

    /**
     * 位运算
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     */
    public String solution2(String s) {
        int low = 0, high = 0;
        for (char ch : s.toCharArray()) {
            if (Character.isLowerCase(ch)) {
                low |= 1 << ch - 'a';
            } else {
                high |= 1 << ch - 'A';
            }
        }
        for (int i = 25; i >= 0; i--) {
            if ((low & high & (1 << i)) != 0) {
                return String.valueOf((char) ('A' + i));
            }
        }

        return "";
    }
}
//leetcode submit region end(Prohibit modification and deletion)
