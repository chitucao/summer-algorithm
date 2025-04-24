//给你一个字符串数组，请你将 字母异位词 组合在一起。可以按任意顺序返回结果列表。
//
// 字母异位词 是由重新排列源单词的字母得到的一个新单词，所有源单词中的字母通常恰好只用一次。
//
//
//
// 示例 1:
//
//
//输入: strs = ["eat", "tea", "tan", "ate", "nat", "bat"]
//输出: [["bat"],["nat","tan"],["ate","eat","tea"]]
//
// 示例 2:
//
//
//输入: strs = [""]
//输出: [[""]]
//
//
// 示例 3:
//
//
//输入: strs = ["a"]
//输出: [["a"]]
//
//
//
// 提示：
//
//
// 1 <= strs.length <= 10⁴
// 0 <= strs[i].length <= 100
// strs[i] 仅包含小写字母
//
//
// Related Topics 数组 哈希表 字符串 排序 👍 1326 👎 0

import java.util.*;

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：排序
 * 解法2：计数
 */
class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        return solution2(strs);
    }

    /**
     * 排序
     * 时间复杂度 O(nklogk)
     * 空间复杂度 O(nk)
     * #思路
     * 对每个字符串转成字符数组后排序，相同字母的字符串排序后是一样的
     */
    public List<List<String>> solution1(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();
        for (String str : strs) {

            // 这里对char数组进行排序
            char[] array = str.toCharArray();
            Arrays.sort(array);
            String key = new String(array);


            List<String> list = map.getOrDefault(key, new ArrayList<>());
            list.add(str);
            map.put(key, list);
        }

        return new ArrayList<>(map.values());
    }

    /**
     * 排序
     * 时间复杂度 O(n(k+字符集))
     * 空间复杂度 O(n(k+字符集))
     * #思路
     * 使用26数组，记录字母和字母出现的次数，自然排序；
     */
    public List<List<String>> solution2(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();
        for (String str : strs) {

            int[] counts = new int[26];
            int length = str.length();
            for (int i = 0; i < length; i++) {
                counts[str.charAt(i) - 'a']++;
            }

            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 26; i++) {
                if (counts[i] != 0) {
                    sb.append((char) ('a' + i));
                    sb.append(counts[i]);
                }
            }

            String key = sb.toString();
            List<String> list = map.getOrDefault(key, new ArrayList<>());
            list.add(str);
            map.put(key, list);
        }

        return new ArrayList<>(map.values());
    }

}
//leetcode submit region end(Prohibit modification and deletion)
