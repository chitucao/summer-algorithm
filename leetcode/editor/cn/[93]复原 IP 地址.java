//有效 IP 地址 正好由四个整数（每个整数位于 0 到 255 之间组成，且不能含有前导 0），整数之间用 '.' 分隔。
//
//
// 例如："0.1.2.201" 和 "192.168.1.1" 是 有效 IP 地址，但是 "0.011.255.245"、"192.168.1.312"
//和 "192.168@1.1" 是 无效 IP 地址。
//
//
// 给定一个只包含数字的字符串 s ，用以表示一个 IP 地址，返回所有可能的有效 IP 地址，这些地址可以通过在 s 中插入 '.' 来形成。你 不能 重新
//排序或删除 s 中的任何数字。你可以按 任何 顺序返回答案。
//
//
//
// 示例 1：
//
//
//输入：s = "25525511135"
//输出：["255.255.11.135","255.255.111.35"]
//
//
// 示例 2：
//
//
//输入：s = "0000"
//输出：["0.0.0.0"]
//
//
// 示例 3：
//
//
//输入：s = "101023"
//输出：["1.0.10.23","1.0.102.3","10.1.0.23","10.10.2.3","101.0.2.3"]
//
//
//
//
// 提示：
//
//
// 0 <= s.length <= 20
// s 仅由数字组成
//
// Related Topics 字符串 回溯 👍 795 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.List;
import java.util.ArrayList;

/**
 * 解法1：回溯
 */
class Solution {
    public List<String> restoreIpAddresses(String s) {
        return solution0(s);
    }

    /**
     * 回溯
     * 时间复杂度 O(3^4 * n)     每一个区间有三种情况，一共四位，3^4，拼接的时候时间复杂度为O(n)
     * 空间复杂度 O(SEG_COUNT)   临时答案的长度
     * #思路
     * 回溯包含两个部分，一个是ip地址的当前区间segId（最多4），另一个是当前的数字位置segPos；
     * 选择的是数字的大小
     * 特殊情况
     * 1.没达到四个区间就遍历完字符串；
     * 2.当前区间第一位为0；
     * 遍历字符串的每一位，计算数字组合的大小，并进入下一位，找到所有情况；
     */
    int n;  // 长度
    final int SEG_COUNT = 4;     // 四段
    int[] segment = new int[SEG_COUNT];  // ip段数组
    List<String> res = new ArrayList<>();   // 最终结果


    public List<String> solution1(String s) {
        n = s.length();
        backtrack(s, 0, 0);
        return res;
    }

    // 回溯只有在达到末尾（找到一个合适的组合或者不满足边界条件的）的时候return
    private void backtrack(String s, int segId, int segPos) {
        // 正好遍历完四段并且遍历完字符串，加入当前结果，注意不会有大于SEG_COUNT的情况，这里直接return了
        if (segId == SEG_COUNT) {
            if (segPos == n) {
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < SEG_COUNT; i++) {
                    sb.append(segment[i]);
                    if (i != SEG_COUNT - 1) {
                        sb.append(".");
                    }
                }
                res.add(sb.toString());
            }
            return; // 到达四段的时候就可以return了
        }

        // 如果提前到达了末尾
        // 字符串遍历完也可以return了
        if (segPos == n) {
            return;
        }

        // 如果是前导0，当前位只能是0这一种情况
        if (s.charAt(segPos) == '0') {
            segment[segId] = 0;
            backtrack(s, segId + 1, segPos + 1);
        }

        // 遍历所有的情况
        int num = 0;
        for (int segEnd = segPos; segEnd < n; segEnd++) {     // 注意这里是一个遍历，所以包含所有情况
            num = num * 10 + s.charAt(segEnd) - '0';
            if (num > 0 && num <= 255) {
                segment[segId] = num;
                backtrack(s, segId + 1, segEnd + 1);    // 注意这里可能会return，也就是num可以是别的情况  // 注意这里是segEnd+1
            } else {
                // 注意如果当前的数字是大于255就没必要继续了，可以跳出当前整个循环
                break;
            }
        }
    }

    public List<String> solution0(String s) {
        if (s == null || s.length() == 0) {
            return res;
        }
        n = s.length();
        bt(s, 0, 0);
        return res;
    }

    private void bt(String s, int segId, int posId) {
        n = s.length();
        if (segId == SEG_COUNT) {
            if (posId == n) {
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < SEG_COUNT; i++) {
                    sb.append(segment[i]);
                    if (i != SEG_COUNT - 1) {
                        sb.append('.');
                    }
                }
                res.add(sb.toString());
            }
            return;
        }

        if (posId == n) {
            return;
        }

        if (s.charAt(posId) == '0') {
            segment[segId] = 0;
            bt(s, segId + 1, posId + 1);
        }

        int num = 0;
        for (int i = posId; i < n; i++) {
            num = num * 10 + s.charAt(i) - '0';
            if (num > 0 && num <= 255) {
                segment[segId] = num;
                bt(s, segId + 1, i + 1);
            } else {
                break;
            }
        }

    }
}
//leetcode submit region end(Prohibit modification and deletion)
