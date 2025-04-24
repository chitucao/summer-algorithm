//在字符串 s 中找出第一个只出现一次的字符。如果没有，返回一个单空格。 s 只包含小写字母。
//
// 示例 1:
//
//
//输入：s = "abaccdeff"
//输出：'b'
//
//
// 示例 2:
//
//
//输入：s = ""
//输出：' '
//
//
//
//
// 限制：
//
// 0 <= s 的长度 <= 50000
// Related Topics 队列 哈希表 字符串 计数 👍 184 👎 0


import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：哈希表 频次
 * 解法2：哈希表 首次索引
 * 解法3：哈希表+首次索引+队列延迟删除
 */
class Solution {

    public char firstUniqChar(String s) {
        return solution0(s);
    }

    /**
     * 哈希表 频次
     * 时间复杂度 O(n)
     * 空间复杂度 O(k)   k是所有字母的数量
     */
    public char solution1(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (map.get(ch) == 1) {
                return ch;
            }
        }
        return ' ';
    }


    /**
     * 哈希表 首次索引
     * 时间复杂度 O(n)
     * 空间复杂度 O(k)   k是所有字母的数量
     * #思路
     * 1.存储首次索引，重复设置为-1；
     * 2.遍历找到最小的那个索引位置；
     */
    public char solution2(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (map.containsKey(ch)) {
                map.put(ch, -1);
            } else {
                map.put(ch, i);
            }
        }
        int minPos = s.length();
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            int pos = entry.getValue();
            if (pos != -1) {
                minPos = Math.min(minPos, pos);
            }
        }

        return minPos == s.length() ? ' ' : s.charAt(minPos);
    }

    /**
     * 哈希表+首次索引+队列延迟删除
     * 时间复杂度 O(n)
     * 空间复杂度 O(k)   k是有限字母的数量
     * #思路
     * 1.队列是延迟删除，能够保证前面放入的元素能够优先出队；
     */
    private static class Pair {
        char ch;
        int freq;

        public Pair(char ch, int freq) {
            this.ch = ch;
            this.freq = freq;
        }
    }

    public char solution3(String s) {
        int n = s.length();

        HashMap<Character, Integer> map = new HashMap<>();
        Queue<Pair> queue = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if (!map.containsKey(ch)) {
                map.put(ch, i);
                queue.offer(new Pair(ch, i));
            } else {
                map.put(ch, -1);
                while (!queue.isEmpty() && map.get(queue.peek().ch) == -1) {
                    queue.poll();
                }
            }
        }
        return queue.isEmpty() ? ' ' : queue.poll().ch;
    }

    public char solution0(String s) {
        int n = s.length();
        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if (map.containsKey(ch)) {
                map.put(ch, -1);
            } else {
                map.put(ch, i);
            }
        }
        int first = n;
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            int idx = entry.getValue();
            if (idx != -1) {
                first = Math.min(first, idx);
            }
        }
        return first == n ? ' ' : s.charAt(first);
    }
}
//leetcode submit region end(Prohibit modification and deletion)
