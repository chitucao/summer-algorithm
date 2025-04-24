//给定一个单词列表 words 和一个整数 k ，返回前 k 个出现次数最多的单词。
//
// 返回的答案应该按单词出现频率由高到低排序。如果不同的单词有相同出现频率， 按字典顺序 排序。
//
//
//
// 示例 1：
//
//
//输入: words = ["i", "love", "leetcode", "i", "love", "coding"], k = 2
//输出: ["i", "love"]
//解析: "i" 和 "love" 为出现次数最多的两个单词，均为2次。
//    注意，按字母顺序 "i" 在 "love" 之前。
//
//
// 示例 2：
//
//
//输入: ["the", "day", "is", "sunny", "the", "the", "the", "sunny", "is", "is"],
//k = 4
//输出: ["the", "is", "sunny", "day"]
//解析: "the", "is", "sunny" 和 "day" 是出现次数最多的四个单词，
//    出现次数依次为 4, 3, 2 和 1 次。
//
//
//
//
// 注意：
//
//
// 1 <= words.length <= 500
// 1 <= words[i] <= 10
// words[i] 由小写英文字母组成。
// k 的取值范围是 [1, 不同 words[i] 的数量]
//
//
//
//
// 进阶：尝试以 O(n log k) 时间复杂度和 O(n) 空间复杂度解决。
//
// Related Topics 字典树 哈希表 字符串 桶排序 计数 排序 堆（优先队列） 👍 588 👎 0

//leetcode submit region begin(Prohibit modification and deletion)

import java.util.*;

/**
 * 解法1：哈希映射+排序
 * 解法2：哈希映射+优先队列（小顶堆）
 */
class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        return solution2(words, k);
    }

    /**
     * 哈希映射+排序
     * 时间复杂度 O(n*l + mlogm*l) n表示字符串数组长度，m表示字符串种类数，l表示字符串哈希的复杂度（可以理解为字符串平均长度）
     * 空间复杂度 O(m*l + logm)
     */
    public List<String> solution1(String[] words, int k) {
        int n = words.length;
        HashMap<String, Integer> cnt = new HashMap<>();
        for (String word : words) {
            cnt.put(word, cnt.getOrDefault(word, 0) + 1);
        }
        List<String> keys = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : cnt.entrySet()) {
            keys.add(entry.getKey());
        }
        Collections.sort(keys, new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                // 这里可以理解为从大到小排序，数量相同就比较key字典序
                return Objects.equals(cnt.get(o1), cnt.get(o2)) ? o1.compareTo(o2) : cnt.get(o2) - cnt.get(o1);
            }
        });
        return keys.subList(0, k);
    }

    /**
     * 哈希映射+优先队列（小顶堆）
     * 时间复杂度 O(n*l + mlogk * l)
     * 空间复杂度 O(m*l + k*l)
     * #思路
     * 对比上面，排序时不需要比较所有元素，siftdown只需要比较堆中的k个元素
     */
    public List<String> solution2(String[] words, int k) {
        int n = words.length;
        HashMap<String, Integer> cnt = new HashMap<>();
        for (String word : words) {
            cnt.put(word, cnt.getOrDefault(word, 0) + 1);
        }

        PriorityQueue<String> queue = new PriorityQueue<>((o1, o2) -> {
            // 注意这里是小顶堆，和上面解法排序相反
            return Objects.equals(cnt.get(o2), cnt.get(o1)) ? o2.compareTo(o1) : cnt.get(o1) - cnt.get(o2);
        });

        // 注意这里是遍历的map，不能遍历word
        for (String word : cnt.keySet()) {
            queue.add(word);
            if (queue.size() > k) {
                queue.poll();
            }
        }

        List<String> res = new ArrayList<>();
        while (!queue.isEmpty()) {
            res.add(queue.poll());
        }
        Collections.reverse(res);
        return res;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
