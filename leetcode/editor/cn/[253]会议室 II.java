//给你一个会议时间安排的数组 intervals ，每个会议时间都会包括开始和结束的时间 intervals[i] = [starti, endi] ，返回
//所需会议室的最小数量 。
//
//
//
// 示例 1：
//
//
//输入：intervals = [[0,30],[5,10],[15,20]]
//输出：2
//
//
// 示例 2：
//
//
//输入：intervals = [[7,10],[2,4]]
//输出：1
//
//
//
//
// 提示：
//
//
// 1 <= intervals.length <= 10⁴
// 0 <= starti < endi <= 10⁶
//
// Related Topics 贪心 数组 双指针 排序 堆（优先队列） 👍 427 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * 解法1：优先队列 小顶堆
 * 解法2：有序化双指针
 * <p>
 * Extend
 * 牛客BM96 主持人调度（二） https://www.nowcoder.com/practice/4edf6e6d01554870a12f218c94e8a299
 */
class Solution {
    public int minMeetingRooms(int[][] intervals) {
        return solution0(intervals);
    }


    /**
     * 优先队列 小顶堆
     * 时间复杂度 O(nlog(n))
     * 空间复杂度 O(n)
     * #思路
     * 1.将所有元素按照会议开始时间排序；
     * 2.按照会议的结束时间构建小顶堆，默认第一个设置为排序后的第一个元素；
     * 3.加入元素时，判断小顶堆堆顶元素是否空闲，若空闲，则取出后更新结束时间重新插入，若不空闲，新开房间插入；
     * 4.处理完所有的会议，堆的大小即房间的数量；
     * <p>
     * 优先队列存放最早结束的时间，每次都需要更新，如果新加入的开始时间小于
     */
    public int solution1(int[][] intervals) {
        if (intervals == null || intervals.length == 0) {
            return 0;
        }
        int n = intervals.length;

        // 按会议开始时间排序
        Arrays.sort(intervals, (o1, o2) -> o1[0] - o2[0]);

        // 构建小顶堆，存放结束时间
        PriorityQueue<Integer> queue = new PriorityQueue<>();
        queue.add(intervals[0][1]);
        for (int i = 1; i < n; i++) {
            if (intervals[i][0] >= queue.peek()) {
                queue.poll();
            }
            queue.add(intervals[i][1]);
        }
        return queue.size();
    }


    /**
     * 有序化双指针
     * 时间复杂度 O(nlog(n)) 排序所用的时间
     * 空间复杂度 O(n)
     * #思路
     * 开始时间和结束时间分开处理；
     * 1.将开始时间和结束时间分别存入两个数组并排序，并且定义两个数组的指针start、end；
     * 2.若start < end，说明没有会议结束，需要新开房间，否则说明一个会议已经结束，自增结束时间指针end；
     */
    public int solution2(int[][] intervals) {
        if (intervals == null || intervals.length == 0) {
            return 0;
        }

        int n = intervals.length;

        int[] startRange = new int[n];
        int[] endRange = new int[n];

        for (int i = 0; i < n; i++) {
            startRange[i] = intervals[i][0];
            endRange[i] = intervals[i][1];
        }

        Arrays.sort(startRange);
        Arrays.sort(endRange);

        int start = 0;
        int end = 0;
        int ans = 0;

        while (start < n) {
            if (startRange[start] >= endRange[end]) {
                ans--;
                end++;
            }

            start++;
            ans++;
        }

        return ans;
    }

    public int solution0(int[][] intervals) {
        if (intervals == null || intervals.length == 0) {
            return 0;
        }
        int n = intervals.length;

        Arrays.sort(intervals, (o1, o2) -> o1[0] - o2[0]);

        PriorityQueue<Integer> queue = new PriorityQueue<>();
        queue.add(intervals[0][1]);

        for (int i = 1; i < n; i++) {
            if (intervals[i][0] >= queue.peek()) {
                queue.poll();
            }
            queue.add(intervals[i][1]);
        }

        return queue.size();
    }
}
//leetcode submit region end(Prohibit modification and deletion)
