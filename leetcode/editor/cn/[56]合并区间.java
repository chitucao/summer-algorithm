//以数组 intervals 表示若干个区间的集合，其中单个区间为 intervals[i] = [starti, endi] 。请你合并所有重叠的区间，并返
//回 一个不重叠的区间数组，该数组需恰好覆盖输入中的所有区间 。
//
//
//
// 示例 1：
//
//
//输入：intervals = [[1,3],[2,6],[8,10],[15,18]]
//输出：[[1,6],[8,10],[15,18]]
//解释：区间 [1,3] 和 [2,6] 重叠, 将它们合并为 [1,6].
//
//
// 示例 2：
//
//
//输入：intervals = [[1,4],[4,5]]
//输出：[[1,5]]
//解释：区间 [1,4] 和 [4,5] 可被视为重叠区间。
//
//
//
// 提示：
//
//
// 1 <= intervals.length <= 10⁴
// intervals[i].length == 2
// 0 <= starti <= endi <= 10⁴
//
// Related Topics 数组 排序 👍 1303 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.*;

/**
 * 解法1：排序合并
 */
class Solution {

    public int[][] merge(int[][] intervals) {
        return solution0(intervals);
    }

    /**
     * 排序合并
     * 时间复杂度 O(nlog(n)) 主要是排序花费的时间
     * 空间复杂度 O(log(n))  排序的栈空间
     * #思路
     * 1.按照每个区间的第一个元素排序 Arrays.sort();
     * 2.遍历区间数组，找到当前区间数组的左指针L和右指针R；
     * 3.判断现有合并区间（返回值的最后一个元素）的右边元素和指针L的关系；
     * 4.1.如果小于L，返回值直接加入一个新的区间； （区间元素相加也可能是返回值初始为空的情况）；
     * 4.2.如果大于L，判断和扩大扩大返回值最后一个元素的右区间 （注意这里需要判断，当前右区间并不一定比原来的大）；
     */
    public int[][] solution1(int[][] intervals) {
        if (intervals == null || intervals.length == 0) {
            return new int[0][2];
        }
        // 区间第一个元素排序
        Arrays.sort(intervals, new Comparator<int[]>() {
            @Override
            public int compare(int[] o1, int[] o2) {
                return o1[0] - o2[0];
            }
        });

        List<int[]> merged = new ArrayList<>();


        for (int i = 0; i < intervals.length; i++) {
            int l = intervals[i][0];
            int r = intervals[i][1];
            // 如果初始为空或者r大于当前区间尾部元素
            if (merged.size() == 0 || merged.get(merged.size() - 1)[1] < l) {
                merged.add(new int[]{l, r});
            } else {
                merged.get(merged.size() - 1)[1] = Math.max(merged.get(merged.size() - 1)[1], r);
            }
        }

        // 注意这个语法，构造方法是一个数字，数组的第一个大小是集合的大小
        return merged.toArray(new int[merged.size()][]);
    }

    public int[][] solution0(int[][] intervals) {
        if (intervals == null || intervals.length == 0 || intervals[0].length == 0) {
            return new int[0][2];
        }

        int n = intervals.length;

        Arrays.sort(intervals, (o1, o2) -> o1[0] - o2[0]);

        List<int[]> merged = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int l = intervals[i][0];
            int r = intervals[i][1];
            if (merged.isEmpty() || l > merged.get(merged.size() - 1)[1]) {
                merged.add(new int[]{l, r});
            } else {
                merged.get(merged.size() - 1)[1] = Math.max(merged.get(merged.size() - 1)[1], r);
            }
        }

        return merged.toArray(new int[merged.size()][]);
    }

}
//leetcode submit region end(Prohibit modification and deletion)
