//给定两个字符串, s 和 goal。如果在若干次旋转操作之后，s 能变成 goal ，那么返回 true 。 
//
// s 的 旋转操作 就是将 s 最左边的字符移动到最右边。 
//
// 
// 例如, 若 s = 'abcde'，在旋转一次之后结果就是'bcdea' 。 
// 
//
// 
//
// 示例 1: 
//
// 
//输入: s = "abcde", goal = "cdeab"
//输出: true
// 
//
// 示例 2: 
//
// 
//输入: s = "abcde", goal = "abced"
//输出: false
// 
//
// 
//
// 提示: 
//
// 
// 1 <= s.length, goal.length <= 100 
// s 和 goal 由小写英文字母组成 
// 
//
// Related Topics 字符串 字符串匹配 👍 273 👎 0

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：拼接+匹配
 * 解法2：枚举旋转的每种情况
 * 解法3：拼接+KMP
 */
class Solution {
    public boolean rotateString(String s, String goal) {
        return solution2(s, goal);
    }

    /**
     * 拼接+匹配
     * 时间复杂度 O(n^2)
     * 空间复杂度 O(n)
     * 可以使用kmp将时间复杂度降低到O(n)，空间复杂度O(1)，对应的是leetcode28
     */
    public boolean solution1(String s, String goal) {
        return s.length() == goal.length() && (s + s).contains(goal);
    }

    /**
     * 枚举旋转的每种情况
     * 时间复杂度 O(n^2)
     * 空间复杂度 O(1)
     * #思路 s旋转k次之后，对应的s的字符位置是s.charAt((k+j)%n),枚举每一种旋转情况
     */
    public boolean solution2(String s, String goal) {
        int n = s.length();
        int m = goal.length();
        if (n != m) {
            return false;
        }
        for (int k = 0; k < n; k++) {
            int j = 0;
            while (j < n && goal.charAt((k + j) % n) == s.charAt(j)) {
                j++;
            }
            if (j == n) {
                return true;
            }
        }
        return false;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
