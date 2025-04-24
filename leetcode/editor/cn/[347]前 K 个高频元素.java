//给你一个整数数组 nums 和一个整数 k ，请你返回其中出现频率前 k 高的元素。你可以按 任意顺序 返回答案。 
//
// 
//
// 示例 1: 
//
// 
//输入: nums = [1,1,1,2,2,3], k = 2
//输出: [1,2]
// 
//
// 示例 2: 
//
// 
//输入: nums = [1], k = 1
//输出: [1] 
//
// 
//
// 提示： 
//
// 
// 1 <= nums.length <= 10⁵ 
// k 的取值范围是 [1, 数组中不相同的元素的个数] 
// 题目数据保证答案唯一，换句话说，数组中前 k 个高频元素的集合是唯一的 
// 
//
// 
//
// 进阶：你所设计算法的时间复杂度 必须 优于 O(n log n) ，其中 n 是数组大小。 
// Related Topics 数组 哈希表 分治 桶排序 计数 快速选择 排序 堆（优先队列） 👍 883 👎 0

import java.util.*;

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：Map去重统计次数+优先队列保留
 */
class Solution {

    public int[] topKFrequent(int[] nums, int k) {
        return solution1(nums, k);
    }

    /**
     * TreeMap和优先队列(小顶堆)（java标准库）
     * 时间复杂度O(nlogk)    遍历n次 * log(k)的插入小顶堆
     * 空间复杂度O(n)        map的容量
     * #思路
     * 1.先遍历统计次数，然后通过优先队列（小顶堆），每次和小顶堆的最小元素比较判断是否加入当前元素
     */
    private int[] solution1(int[] nums, int k) {
        // 可以去重，用于统计某个数字和某个数字出现的次数
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            if (map.containsKey(num)) {
                map.put(num, map.get(num) + 1);
            } else {
                map.put(num, 1);
            }
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>(
                (a, b) -> map.get(a) - map.get(b)
        );
        for (Integer num : map.keySet()) {
            if (pq.size() < k) {
                pq.add(num);
            } else if (map.get(num) > map.get(pq.peek())) {
                pq.remove();
                pq.add(num);
            }
        }

        int[] arr = new int[pq.size()];

        int i = 0;
        while (!pq.isEmpty()) {
            arr[i] = pq.remove();
            i++;
        }

        return arr;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
