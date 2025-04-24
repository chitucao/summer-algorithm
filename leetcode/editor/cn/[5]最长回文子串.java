//给你一个字符串 s，找到 s 中最长的回文子串。
//
//
//
// 示例 1：
//
//
//输入：s = "babad"
//输出："bab"
//解释："aba" 同样是符合题意的答案。
//
//
// 示例 2：
//
//
//输入：s = "cbbd"
//输出："bb"
//
//
// 示例 3：
//
//
//输入：s = "a"
//输出："a"
//
//
// 示例 4：
//
//
//输入：s = "ac"
//输出："a"
//
//
//
//
// 提示：
//
//
// 1 <= s.length <= 1000
// s 仅由数字和英文字母（大写和/或小写）组成
//
// Related Topics 字符串 动态规划 👍 4658 👎 0

import javax.management.remote.JMXAddressable;

/**
 * 解法1：动态规划
 * 解法2：向中心扩展
 * 解法3：Manacher算法 //undo
 */
//leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public String longestPalindrome(String s) {
        return solution0(s);
    }

    /**
     * 动态规划
     * 时间复杂度 O(n^2)  动态转移的次数
     * 空间复杂度 O(n^2)
     * <p>
     * 转移方程：如果P(i,j) 是回文的，并且i-1和j+1是相等的，那么P(i-1,j+1)也是一个回文串
     * 初始化，所有一个元素长度的位置都是回文串；
     * 转移思路，根据回文串的长度开始遍历，从2开始，内层循环找到左边界和右边界，i从0开始；
     * 注意长度为1,2,3并且相等时的特殊情况
     * a.s[i] == s[j]  j-i<3（表示最多三个元素） 那么dp[i][j] == true；
     * b.大于3个长度 dp[i][j] = dp[i+1][j-1]；
     * 定义变量begin记录开始位置，maxLen记录最大长度，方便最后的截取
     */
    public String solution1(String s) {
        if (s == null || s.length() < 2) {
            return s;
        }
        int len = s.length();

        int begin = 0;
        int maxLen = 1;

        boolean[][] dp = new boolean[len][len]; // 一维二维分别表示回文串的起始位置

        // 初始化，长度为1的元素一定是回文
        for (int i = 0; i < s.length(); i++) {
            dp[i][i] = true;
        }

        // 枚举字符串的长度L，从2开始
        for (int L = 2; L <= len; L++) {
            // i表示左边界，j表示右边界，j = i + L - 1;
            for (int i = 0; i < len; i++) {
                int j = i + L - 1;
                if (j >= len) {
                    break;
                }

                if (s.charAt(i) != s.charAt(j)) {
//                    dp[i][j] = false;
                    continue;
                } else {
                    // 长度为2时的特殊情况
                    if (j - i < 3) {
                        dp[i][j] = true;
                    } else {
                        dp[i][j] = dp[i + 1][j - 1];
                    }
                }

                // 确定最大长度
                if (dp[i][j] && L > maxLen) {
                    begin = i;
                    maxLen = L;
                }
            }
        }
        return s.substring(begin, begin + maxLen);
    }

    /**
     * 中心扩展法
     * 时间复杂度 O(n^2)  遍历次数x最大扩展次数
     * 空间复杂度 O(1)
     * <p>
     * #思路
     * 遍历每个元素，向边上扩展，扩展过程中判断i-1和i+1是否相等
     * 需要考虑长度为2的特殊扩展情况
     */
    public String solution2(String s) {
        if (s == null || s.length() < 2) {
            return s;
        }

        int len = s.length();
        int start = 0;
        int end = 0;

        for (int i = 0; i < s.length(); i++) {
            int len1 = expendAroundCenter(s, i, i);
            int len2 = expendAroundCenter(s, i, i + 1); // 长度为2的特殊情况
            int maxLen = Math.max(len1, len2);

            // 注意这里通过中心点和长度确定左右索引的算法
            // 找到字符串截取的起点和终点，注意这里是在循环里面，maxLen为最大的时候执行截取（start和end最终会达到一个最大值）
            if (maxLen > end - start) {     // 3举例，start = 1-(3-1)/2 = 0,end = 1+3/2 = 2
                start = i - (maxLen - 1) / 2;
                end = i + maxLen / 2;   // end - start 索引都是索引，这里不能+1
            }
        }
        return s.substring(start, end + 1);     // end是索引，所以要+1
    }

    private int expendAroundCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {  // 注意这里最终会多执行一次
            left--;
            right++;
        }
        // 这里记录长度-1是因为最后一次会破坏while条件
        return right - left - 1;
    }

    // Expend+ Manacher算法


    public String solution0(String s) {
        int n = s.length();

        int ansL = 0;
        int ansR = 0;

        for (int i = 0; i < n; i++) {
            int len1 = expendAroundCenter0(s, i, i);
            int len2 = expendAroundCenter0(s, i, i + 1);
            int maxLen = Math.max(len1, len2);
            if (maxLen > ansR - ansL) {
                ansL = i - (maxLen - 1) / 2;
                ansR = i + maxLen / 2;
            }
        }
        return s.substring(ansL, ansR + 1);
    }

    private int expendAroundCenter0(String s, int l, int r) {
        while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
            l--;
            r++;
        }
        return r - l - 1;
    }


}
//leetcode submit region end(Prohibit modification and deletion)
