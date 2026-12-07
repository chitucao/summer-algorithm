//给定两个字符串 s 和 t ，它们只包含小写字母。 
//
// 字符串 t 由字符串 s 随机重排，然后在随机位置添加一个字母。 
//
// 请找出在 t 中被添加的字母。 
//
// 
//
// 示例 1： 
//
// 
//输入：s = "abcd", t = "abcde"
//输出："e"
//解释：'e' 是那个被添加的字母。
// 
//
// 示例 2： 
//
// 
//输入：s = "", t = "y"
//输出："y"
// 
//
// 
//
// 提示： 
//
// 
// 0 <= s.length <= 1000 
// t.length == s.length + 1 
// s 和 t 只包含小写字母 
// 
//
// Related Topics 位运算 哈希表 字符串 排序 👍 585 👎 0

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：字符计数
 * 解法2：求和相减
 * 解法3：异或
 */
class Solution {
    public char findTheDifference(String s, String t) {
        return solution2(s, t);
    }

    /**
     * 字符计数
     * 时间复杂度 O(n)
     * 空间复杂度 O(s)  字符集大小
     */
    public char solution1(String s, String t) {
        int[] chars = new int[26];
        for (char ch : s.toCharArray()) {
            chars[ch - 'a']++;
        }
        for (char ch : t.toCharArray()) {
            if (--chars[ch - 'a'] < 0) {
                return ch;
            }
        }
        return ' ';
    }

    /**
    * 求和相减
    * 时间复杂度 O(n)
    * 空间复杂度 O(1)
     * ## 注意先减后加，t的字符和大于s的字符和
    */
    public char solution2(String s, String t) {
        int sum = 0;
        for (char ch : s.toCharArray()) {
            sum -= ch;
        }
        for (char ch : t.toCharArray()) {
            sum += ch;
        }
        return (char) sum;
    }

    /**
    * 异或
    * 时间复杂度 O(n)
    * 空间复杂度 O(1)
    */
    public char solution3(String s, String t) {
        char ans = 0;
        for (char ch : s.toCharArray()) {
            ans ^= ch;
        }
        for (char ch : t.toCharArray()) {
            ans ^= ch;
        }
        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
