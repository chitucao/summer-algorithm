//给你一个字符串 s 、一个字符串 t 。返回 s 中涵盖 t 所有字符的最小子串。如果 s 中不存在涵盖 t 所有字符的子串，则返回空字符串 "" 。
//
//
//
// 注意：
//
//
// 对于 t 中重复字符，我们寻找的子字符串中该字符数量必须不少于 t 中该字符数量。
// 如果 s 中存在这样的子串，我们保证它是唯一的答案。
//
//
//
//
// 示例 1：
//
//
//输入：s = "ADOBECODEBANC", t = "ABC"
//输出："BANC"
//
//
// 示例 2：
//
//
//输入：s = "a", t = "a"
//输出："a"
//
//
// 示例 3:
//
//
//输入: s = "a", t = "aa"
//输出: ""
//解释: t 中两个字符 'a' 均应包含在 s 的子串中，
//因此没有符合条件的子字符串，返回空字符串。
//
//
//
// 提示：
//
//
// 1 <= s.length, t.length <= 10⁵
// s 和 t 由英文字母组成
//
//
//
//进阶：你能设计一个在 o(n) 时间内解决此问题的算法吗？ Related Topics 哈希表 字符串 滑动窗口 👍 1641 👎 0


import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：滑动窗口+哈希表
 */
class Solution {
    public String minWindow(String s, String t) {
        return solution0(s, t);
    }

    /**
     * 滑动窗口+哈希表
     * 时间复杂度 O(C * |s| + |t|)
     * 空间复杂度 O(C)   C表示字符集，这里是哈希表的长度
     * #思路
     * 1.维护双指针l和r，r用于延伸当前窗口到包含t中的所有元素，l用于收缩去掉左边重复的元素；
     * 2.使用两个哈希表，一个哈希表记录t中所有元素和对应出现的个数，另一个哈希表动态的维护当前窗口元素和对应个数；
     * 3.定义一个check方法，校验动态哈希表中的元素是否满足t哈希表中元素和数量；
     * #Plus
     * 考虑如何优化？ 如果 s=XX⋯XABCXXXX，t=ABC，那么显然 [XX⋯XABC] 是第一个得到的「可行」区间，得到这个可行区间后，我们按照
     * 「收缩」窗口的原则更新左边界，得到最小区间。我们其实做了一些无用的操作，就是更新右边界的时候「延伸」进了很多无用的 X，
     * 更新左边界的时候「收缩」扔掉了这些无用的 X，做了这么多无用的操作，只是为了得到短短的 ABC。没错，其实在 s 中，有的字符
     * 我们是不关心的，我们只关心 t 中出现的字符，我们可不可以先预处理 s，扔掉那些 t 中没有出现的字符，然后再做滑动窗口呢？
     * 也许你会说，这样可能出现 XXABXXC 的情况，在统计长度的时候可以扔掉前两个 X，但是不扔掉中间的 X，怎样解决这个问题呢？
     * 优化后的时空复杂度又是多少？这里代码给出没有优化的版本，以上的三个问题留给读者思考，欢迎大家在评论区给出答案哟。
     */
    Map<Character, Integer> ori = new HashMap<>();  // 统计t中每个元素个数
    Map<Character, Integer> cnt = new HashMap<>();  // 统计滑动窗口中当前元素个数

    public String solution1(String s, String t) {
        // 统计t中每个元素的个数
        int tLen = t.length();
        for (int i = 0; i < tLen; i++) {
            ori.put(t.charAt(i), ori.getOrDefault(t.charAt(i), 0) + 1);
        }

        // 5个关键参数 l,r指针，ansL,ansR最终坐标，len最小长度
        // 滑动窗口指针
        int l = 0;
        int r = -1;

        // 截取字符串
        int ansL = -1;
        int ansR = -1;
        int len = Integer.MAX_VALUE;    // 后面要维护成最小长度

        int sLen = s.length();

        while (r < sLen) {
            ++r;

            // 注意这里++r后可能会出现r==sLen，所以需要加上一个判断条件
            // 找到和ori中出现的元素维护计数
            if (r < sLen && ori.containsKey(s.charAt(r))) {
                cnt.put(s.charAt(r), cnt.getOrDefault(s.charAt(r), 0) + 1);
            }

            // 缩小范围
            while (check() && l <= r) {
                // 如果有更小的子串，更新ansL、ansR、len的值
                if (r - l + 1 < len) {
                    len = r - l + 1;
                    ansL = l;
                    ansR = r + 1;  // 方便下面subString
                }

                // 收缩时碰到相同元素注意减少计数
                // 注意都是用ori进行判断
                if (ori.containsKey(s.charAt(l))) {
                    cnt.put(s.charAt(l), cnt.getOrDefault(s.charAt(l), 0) - 1);
                }

                ++l; // 收缩子串
            }
        }
        return ansL == -1 ? "" : s.substring(ansL, ansR);
    }

    // 遍历判断cnt是否包含ori的所有元素并且数量大于
    private boolean check() {
        for (Map.Entry<Character, Integer> entry : ori.entrySet()) {
            Character key = entry.getKey();
            Integer value = entry.getValue();
            if (!cnt.containsKey(key) || cnt.get(key) < value) {
                return false;
            }
        }
        return true;
    }

    public String solution0(String s, String t) {
        int n1 = s.length();
        int n2 = t.length();

        for (int i = 0; i < n2; i++) {
            char ch = t.charAt(i);
            ori.put(ch, ori.getOrDefault(ch, 0) + 1);
        }

        int ansL = -1;
        int ansR = -1;

        int l = 0;
        int r = -1;
        int len = Integer.MAX_VALUE;

        while (r < n1) {
            r++;


            if (r < n1 && ori.containsKey(s.charAt(r))) {
                char ch = s.charAt(r);
                cnt.put(ch, cnt.getOrDefault(ch, 0) + 1);
            }

            while (check0() && l <= r) {
                if (r - l + 1 < len) {
                    len = r - l + 1;
                    ansL = l;
                    ansR = r + 1;
                }

                char chL = s.charAt(l);
                if (ori.containsKey(chL)) {
                    cnt.put(chL, cnt.getOrDefault(chL, 0) - 1);
                }
                l++;
            }
        }

        return ansL == -1 ? "" : s.substring(ansL, ansR);
    }

    private boolean check0() {
        for (Map.Entry<Character, Integer> entry : ori.entrySet()) {
            char key = entry.getKey();
            int value = entry.getValue();
            if (!cnt.containsKey(key) || cnt.get(key) < value) {
                return false;
            }
        }
        return true;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
