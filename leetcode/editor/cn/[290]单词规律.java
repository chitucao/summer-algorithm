//给定一种规律 pattern 和一个字符串 s ，判断 s 是否遵循相同的规律。 
//
// 这里的 遵循 指完全匹配，例如， pattern 里的每个字母和字符串 s 中的每个非空单词之间存在着双向连接的对应规律。具体来说： 
//
// 
// pattern 中的每个字母都 恰好 映射到 s 中的一个唯一单词。 
// s 中的每个唯一单词都 恰好 映射到 pattern 中的一个字母。 
// 没有两个字母映射到同一个单词，也没有两个单词映射到同一个字母。 
// 
//
// 
//
// 示例1: 
//
// 
//输入: pattern = "abba", s = "dog cat cat dog"
//输出: true 
//
// 示例 2: 
//
// 
//输入:pattern = "abba", s = "dog cat cat fish"
//输出: false 
//
// 示例 3: 
//
// 
//输入: pattern = "aaaa", s = "dog cat cat dog"
//输出: false 
//
// 
//
// 提示: 
//
// 
// 1 <= pattern.length <= 300 
// pattern 只包含小写英文字母 
// 1 <= s.length <= 3000 
// s 只包含小写英文字母和 ' ' 
// s 不包含 任何前导或尾随对空格 
// s 中每个单词都被 单个空格 分隔 
// 
//
// Related Topics 哈希表 字符串 👍 749 👎 0

/**
 * 解法1：遍历
 */
//leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public boolean wordPattern(String pattern, String s) {
        return solution1(pattern, s);
    }

    /**
     * 双hashmap遍历
     * 时间复杂度 O(m+n)
     * 空间复杂度 O(m+n)
     *
     * #思路
     * 遍历pattern
     *
     */
    public boolean solution1(String pattern, String s) {
        Map<String, Character> str2ch = new HashMap<>();
        Map<Character, String> ch2str = new HashMap<>();

        int m = pattern.length();
        int n = s.length();
        int i = 0;
        for (int j = 0; j < m; j++) {
            char ch = pattern.charAt(j);
            // 防止s遍历完了，但是pattern还没有遍历完
            if (i >= n) {
                return false;
            }
            int k = i;

            // 注意这里不要漏掉边界条件k < n
            while (k < n && s.charAt(k) != ' ') {
                k++;
            }
            String str = s.substring(i, k);

            if (str2ch.containsKey(str) && str2ch.get(str) != ch) {
                return false;
            }

            if (ch2str.containsKey(ch) && !Objects.equals(ch2str.get(ch), str)) {
                return false;
            }
            ch2str.put(ch, str);
            str2ch.put(str, ch);

            //
            i = k + 1;
        }

        // 防止pattern遍历完了，但是s没有遍历完
        return i > n;

    }
}
//leetcode submit region end(Prohibit modification and deletion)
