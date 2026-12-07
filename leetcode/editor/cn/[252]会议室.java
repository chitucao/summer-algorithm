//给定一个会议时间安排的数组 intervals ，其中 intervals[i] = [starti, endi]。 
//
// 一个人可以参加所有会议，只要没有两个会议的时间段重叠。在时间 t 结束的会议和在时间 t 开始的会议不重叠。 
//
// 如果一个人能够参加这里面的全部会议，返回 true，否则返回 false。 
//
// 
//
// 示例 1： 
//
// 
//输入：intervals = [[0,30],[5,10],[15,20]]
//输出：false
// 
//
// 示例 2： 
//
// 
//输入：intervals = [[7,10],[2,4]]
//输出：true
// 
//
// 
//
// 提示： 
//
// 
// 0 <= intervals.length <= 10⁴ 
// intervals[i].length == 2 
// 0 <= starti < endi <= 10⁶ 
// 
//
// Related Topics 数组 排序 快速排序 👍 177 👎 0

/**
 * 解法1：开始时间排序+比较相邻区间
 */
//leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public boolean canAttendMeetings(int[][] intervals) {
        return solution1(intervals);
    }

    /**
     * 开始时间排序+比较相邻区间
     * 时间复杂度 O(nlogn)  排序
     * 空间复杂度 O(logn)   排序用的栈空间
     */
    public boolean solution1(int[][] intervals) {
        // 按开始时间排序
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] < intervals[i - 1][1]) {
                return false;
            }
        }
        return true;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
