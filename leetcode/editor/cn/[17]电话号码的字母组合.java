//给定一个仅包含数字 2-9 的字符串，返回所有它能表示的字母组合。答案可以按 任意顺序 返回。 
//
// 给出数字到字母的映射如下（与电话按键相同）。注意 1 不对应任何字母。 
//
// 
//
// 
//
// 示例 1： 
//
// 
//输入：digits = "23"
//输出：["ad","ae","af","bd","be","bf","cd","ce","cf"]
// 
//
// 示例 2： 
//
// 
//输入：digits = ""
//输出：[]
// 
//
// 示例 3： 
//
// 
//输入：digits = "2"
//输出：["a","b","c"]
// 
//
// 
//
// 提示： 
//
// 
// 0 <= digits.length <= 4 
// digits[i] 是范围 ['2', '9'] 的一个数字。 
// 
// Related Topics 哈希表 字符串 回溯 👍 1703 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.Map;
import java.util.List;
import java.util.ArrayList;

/**
 * 解法1：回溯
 */
class Solution {
    public List<String> letterCombinations(String digits) {
        return solution1(digits);
    }

    /**
     * 回溯
     * 时间复杂度 O(3^m * 4^n)   m表示3个字母的数字个数，n表示4个字母的个数，一共m+n个字母
     * 空间复杂度 O(m+n)         主要是回溯递归栈的层数，就是数字的大小 m+n
     */
    public List<String> solution1(String digits) {
        List<String> res = new ArrayList<>();
        if (digits == null || digits.length() == 0) {
            return res;
        }
        Map<Character, String> phoneMap = new HashMap<Character, String>() {{
            put('2', "abc");
            put('3', "def");
            put('4', "ghi");
            put('5', "jkl");
            put('6', "mno");
            put('7', "pqrs");
            put('8', "tuv");
            put('9', "wxyz");
        }};
        backtrack(digits, phoneMap, 0, res, new StringBuilder());
        return res;
    }

    private void backtrack(String digits, Map<Character, String> phoneMap, int idx, List<String> res, StringBuilder sb) {
        if (idx == digits.length()) {
            res.add(sb.toString());
            return;
        }

        char digit = digits.charAt(idx);
        String value = phoneMap.get(digit);
        for (int i = 0; i < value.length(); i++) {
            // 选择当前位置和不选择当前位置
            sb.append(value.charAt(i));
            backtrack(digits, phoneMap, idx + 1, res, sb);
            sb.deleteCharAt(idx);
        }
    }
}
//leetcode submit region end(Prohibit modification and deletion)
