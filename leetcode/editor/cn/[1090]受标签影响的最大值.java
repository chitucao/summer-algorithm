//我们有一个 n 项的集合。给出两个整数数组 values 和 labels ，第 i 个元素的值和标签分别是 values[i] 和 labels[i]。还
//会给出两个整数 numWanted 和 useLimit 。
//
// 从 n 个元素中选择一个子集 s :
//
//
// 子集 s 的大小 小于或等于 numWanted 。
// s 中 最多 有相同标签的 useLimit 项。
//
//
// 一个子集的 分数 是该子集的值之和。
//
// 返回子集 s 的最大 分数 。
//
//
//
// 示例 1：
//
//
//输入：values = [5,4,3,2,1], labels = [1,1,2,2,3], numWanted = 3, useLimit = 1
//输出：9
//解释：选出的子集是第一项，第三项和第五项。
//
//
// 示例 2：
//
//
//输入：values = [5,4,3,2,1], labels = [1,3,3,3,2], numWanted = 3, useLimit = 2
//输出：12
//解释：选出的子集是第一项，第二项和第三项。
//
//
// 示例 3：
//
//
//输入：values = [9,8,8,7,6], labels = [0,0,0,1,1], numWanted = 3, useLimit = 1
//输出：16
//解释：选出的子集是第一项和第四项。
//
//
//
//
// 提示：
//
//
// n == values.length == labels.length
// 1 <= n <= 2 * 10⁴
// 0 <= values[i], labels[i] <= 2 * 10⁴
// 1 <= numWanted, useLimit <= n
//
//
// Related Topics 贪心 数组 哈希表 计数 排序 👍 89 👎 0

//leetcode submit region begin(Prohibit modification and deletion)

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * 解法1：贪心（排序+哈希映射）
 */
class Solution {
    public int largestValsFromLabels(int[] values, int[] labels, int numWanted, int useLimit) {
        return solution1(values, labels, numWanted, useLimit);
    }

    /**
     * 贪心（排序+哈希映射）
     * 时间复杂度 O(nlogn)
     * 空间复杂度 O(n)
     *
     * #思路
     * 从大到小排序，遍历优先选择分值大的
     */
    public int solution1(int[] values, int[] labels, int numWanted, int useLimit) {
        int n = values.length;
        Integer[] ids = new Integer[n];

        // 这里初始化所有id，然后根据分值排序
        for (int i = 0; i < n; i++) {
            ids[i] = i;
        }

        // 注意这里只有对象类型才能排序
        Arrays.sort(ids, (a, b) -> values[b] - values[a]);

        int ans = 0;
        int choose = 0;

        Map<Integer, Integer> labelCnt = new HashMap<>();

        for (int i = 0; i < n && choose < numWanted; i++) {
            int label = labels[ids[i]];
            if (labelCnt.containsKey(label) && labelCnt.get(label) == useLimit) {
                continue;
            }

            ans += values[ids[i]];
            choose++;
            labelCnt.put(label,labelCnt.getOrDefault(label, 0) + 1);
        }

        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
