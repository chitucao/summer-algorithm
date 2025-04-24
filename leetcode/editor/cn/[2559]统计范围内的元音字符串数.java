//给你一个下标从 0 开始的字符串数组 words 以及一个二维整数数组 queries 。
//
// 每个查询 queries[i] = [li, ri] 会要求我们统计在 words 中下标在 li 到 ri 范围内（包含 这两个值）并且以元音开头和结尾
//的字符串的数目。
//
// 返回一个整数数组，其中数组的第 i 个元素对应第 i 个查询的答案。
//
// 注意：元音字母是 'a'、'e'、'i'、'o' 和 'u' 。
//
//
//
// 示例 1：
//
//
//输入：words = ["aba","bcb","ece","aa","e"], queries = [[0,2],[1,4],[1,1]]
//输出：[2,3,0]
//解释：以元音开头和结尾的字符串是 "aba"、"ece"、"aa" 和 "e" 。
//查询 [0,2] 结果为 2（字符串 "aba" 和 "ece"）。
//查询 [1,4] 结果为 3（字符串 "ece"、"aa"、"e"）。
//查询 [1,1] 结果为 0 。
//返回结果 [2,3,0] 。
//
//
// 示例 2：
//
//
//输入：words = ["a","e","i"], queries = [[0,2],[0,1],[2,2]]
//输出：[3,2,1]
//解释：每个字符串都满足这一条件，所以返回 [3,2,1] 。
//
//
//
// 提示：
//
//
// 1 <= words.length <= 10⁵
// 1 <= words[i].length <= 40
// words[i] 仅由小写英文字母组成
// sum(words[i].length) <= 3 * 10⁵
// 1 <= queries.length <= 10⁵
// 0 <= queries[j][0] <= queries[j][1] < words.length
//
//
// Related Topics 数组 字符串 前缀和 👍 59 👎 0

//leetcode submit region begin(Prohibit modification and deletion)
/**
 * 解法1：前缀和
 */
class Solution {
    public int[] vowelStrings(String[] words, int[][] queries) {
        return solution1(words, queries);
    }

    /**
     * 前缀和
     * 时间复杂度 O(n+q)
     * 空间复杂度 O(n)
     */
    public int[] solution1(String[] words, int[][] queries) {
        int n = words.length;
        int[] prifixSums = new int[n + 1];
        for (int i = 0; i < n; i++) {
            int value = isVowelString(words[i]) ? 1 : 0;
            prifixSums[i + 1] = prifixSums[i] + value;
        }
        int q = queries.length;
        int[] ans = new int[q];
        for (int i = 0; i < q; i++) {
            ans[i] = prifixSums[queries[i][1] + 1] - prifixSums[queries[i][0]];
        }
        return ans;
    }

    private boolean isVowelString(String word) {
        return isVowelLetter(word.charAt(0)) && isVowelLetter(word.charAt(word.length() - 1));
    }

    private boolean isVowelLetter(char c) {
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }
}
//leetcode submit region end(Prohibit modification and deletion)
