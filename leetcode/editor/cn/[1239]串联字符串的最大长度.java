//给定一个字符串数组 arr，字符串 s 是将 arr 的含有 不同字母 的 子序列 字符串 连接 所得的字符串。
//
// 请返回所有可行解 s 中最长长度。
//
// 子序列 是一种可以从另一个数组派生而来的数组，通过删除某些元素或不删除元素而不改变其余元素的顺序。
//
//
//
// 示例 1：
//
//
//输入：arr = ["un","iq","ue"]
//输出：4
//解释：所有可能的串联组合是：
//- ""
//- "un"
//- "iq"
//- "ue"
//- "uniq" ("un" + "iq")
//- "ique" ("iq" + "ue")
//最大长度为 4。
//
//
// 示例 2：
//
//
//输入：arr = ["cha","r","act","ers"]
//输出：6
//解释：可能的解答有 "chaers" 和 "acters"。
//
//
// 示例 3：
//
//
//输入：arr = ["abcdefghijklmnopqrstuvwxyz"]
//输出：26
//
//
//
//
// 提示：
//
//
// 1 <= arr.length <= 16
// 1 <= arr[i].length <= 26
// arr[i] 中只含有小写英文字母
//
//
// Related Topics 位运算 数组 字符串 回溯 👍 234 👎 0

//leetcode submit region begin(Prohibit modification and deletion)

import java.util.ArrayList;
import java.util.List;

/**
 * 解法1：回溯+位运算
 * 解法2：暴力遍历+位运算
 */
class Solution {
    public int maxLength(List<String> arr) {
        return solution2(arr);
    }

    /**
     * 回溯+位运算
     * 时间复杂度 O(C + 2^n)  C表示所有字符串的长度和，n表示字符串个数
     * 空间复杂度 O(n)
     * <p>
     * #思路
     * 1.遍历字符串转换成二级制数，方便进行位运算；
     * 2.利用回溯，pos表示是否加入当前掩码，加入时可以判断是否重复做剪枝操作；
     */
    int ans = 0;

    public int solution1(List<String> arr) {
        int n = arr.size();

        List<Integer> masks = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String s = arr.get(i);

            // 当前字符串转换成的二进制表示
            int mask = 0;
            for (int j = 0; j < s.length(); j++) {
                int bits = s.charAt(j) - 'a';
                // 这里表示当前字符串中存在重复元素
                if (((mask >> bits) & 1) != 0) {
                    mask = 0;
                    break;
                }
                mask |= 1 << bits;
            }
            if (mask != 0) {
                masks.add(mask);
            }
        }

        backTrack(masks, 0, 0);

        return ans;
    }

    private void backTrack(List<Integer> masks, int pos, int mask) {
        int n = masks.size();
        if (pos == masks.size()) {
            ans = Math.max(ans, Integer.bitCount(mask));
            return;
        }

        // 1.加入当前mask，在这之前判断做减枝操作
        int m = masks.get(pos);
        if ((m & mask) == 0) {
            backTrack(masks, pos + 1, m | mask);
        }
        // 2.不加入当前mask
        backTrack(masks, pos + 1, mask);
    }

    /**
     * 暴力遍历+位运算
     * 时间复杂度 O(C + 2^n)  C表示所有字符串的长度和，n表示字符串个数
     * 空间复杂度 O(^n)  暴力遍历组合所有排列的长度
     */
    public int solution2(List<String> arr) {
        int n = arr.size();

        int ans = 0;
        List<Integer> masks = new ArrayList<>();
        masks.add(0);

        for (int i = 0; i < n; i++) {
            String s = arr.get(i);

            // 当前字符串转换成的二进制表示
            int mask = 0;
            for (int j = 0; j < s.length(); j++) {
                int bits = s.charAt(j) - 'a';
                // 这里表示当前字符串中存在重复元素
                if (((mask >> bits) & 1) != 0) {
                    mask = 0;
                    break;
                }
                mask |= 1 << bits;
            }

            if (mask == 0) {
                continue;
            }

            int nn = masks.size();
            for (int j = 0; j < nn; j++) {
                int m = masks.get(j);
                if ((m & mask) == 0) {
                    // 这里可以保证新加入的元素坑定是之前集合中没有的
                    masks.add(m | mask);
                    ans = Math.max(ans, Integer.bitCount(m | mask));
                }
            }

        }

        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
