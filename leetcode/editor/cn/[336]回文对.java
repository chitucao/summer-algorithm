//给定一个由唯一字符串构成的 0 索引 数组 words 。
//
// 回文对 是一对整数 (i, j) ，满足以下条件：
//
//
// 0 <= i, j < words.length，
// i != j ，并且
// words[i] + words[j]（两个字符串的连接）是一个回文串。
//
//
// 返回一个数组，它包含 words 中所有满足 回文对 条件的字符串。
//
// 你必须设计一个时间复杂度为 O(sum of words[i].length) 的算法。
//
//
//
// 示例 1：
//
//
//输入：words = ["abcd","dcba","lls","s","sssll"]
//输出：[[0,1],[1,0],[3,2],[2,4]]
//解释：可拼接成的回文串为 ["dcbaabcd","abcddcba","slls","llssssll"]
//
//
// 示例 2：
//
//
//输入：words = ["bat","tab","cat"]
//输出：[[0,1],[1,0]]
//解释：可拼接成的回文串为 ["battab","tabbat"]
//
// 示例 3：
//
//
//输入：words = ["a",""]
//输出：[[0,1],[1,0]]
//
//
//
//
// 提示：
//
//
// 1 <= words.length <= 5000
// 0 <= words[i].length <= 300
// words[i] 由小写英文字母组成
//
//
// Related Topics 字典树 数组 哈希表 字符串 👍 393 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;

/**
 * 解法1：字典树
 *
 * 参考1：https://leetcode.cn/problems/palindrome-pairs/solutions/2347656/you-yu-suo-you-ti-jie-yi-ti-san-jie-qian-2sur/
 */
class Solution {
    public List<List<Integer>> palindromePairs(String[] words) {
        return solution1(words);
    }


    /**
     * 字典树
     * 时间复杂度    O(nk^2) n是列表长度 k是单词平均长度（遍历k*回文判断k/2）    还是会超时
     * 空间复杂度    O(1)
     * <p>
     * # 思路
     * 前缀树是反转构建的，并且构建时存了所有反转单词对应原始的索引位置，以及y（长单词左边部分反转，对应原始单词）对应的suffix（即当前单词索引）
     */
    Node root;

    public List<List<Integer>> solution1(String[] words) {
        int n = words.length;
        root = new Node();

        for (int i = 0; i < n; i++) {
            Node cur = root;
            // 1.1.原始：ABACD
            // 1.2.反转：DCABA
            String rev = new StringBuilder(words[i]).reverse().toString();
            if (isPalindrome(rev)) {
                cur.suffixs.add(i);
            }
            for (int j = 0; j < rev.length(); j++) {
                char ch = rev.charAt(j);
                if (cur.children[ch - 'a'] == null) {
                    cur.children[ch - 'a'] = new Node();
                }
                cur = cur.children[ch - 'a'];
                // 注意这里放在后面，避免和上面重复
                if (isPalindrome(rev.substring(j + 1))) {
                    //1.3 DC.suffix(ABACD)
                    cur.suffixs.add(i);
                }
            }
            // words表示原始单词的反转 DCABA
            cur.words.add(i);
        }


        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String word = words[i];
            Node cur = root;
            int j = 0;
            for (; j < word.length(); j++) {
                // 2.1 AEABA
                // 对应第一种情况
                if (isPalindrome(word.substring(j))) {
                    for (Integer k : cur.words) {
                        // 原始单词是EA，words遍历到的是AE
                        if (k != i) {
                            res.add(Arrays.asList(i, k));
                        }
                    }
                }
                char ch = word.charAt(j);
                if (cur.children[ch - 'a'] == null) {
                    break;
                }
                cur = cur.children[ch - 'a'];
            }
            // 2.2 DC
            if (j == word.length()) {
                for (Integer k : cur.suffixs) {
                    // 2.3 suffix对应ABACD（即原始单词的索引）
                    if (k != i) {
                        res.add(Arrays.asList(i, k));
                    }
                }
            }
        }
        return res;
    }

    private boolean isPalindrome(String s) {
        int i = 0, j = s.length() - 1;
        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }

    class Node {
        // 这里索引c-'a'作为key
        Node[] children;
        // 以当前节点为结束节点的单词索引
        List<Integer> words;
        // 存放可以和当前节点组成回文对的第二个单词索引
        List<Integer> suffixs;

        public Node() {
            children = new Node[26];
            words = new ArrayList<>();
            suffixs = new ArrayList<>();
        }
    }
}
//leetcode submit region end(Prohibit modification and deletion)
