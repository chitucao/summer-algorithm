//给你一个整数数组 nums，有一个大小为 k 的滑动窗口从数组的最左侧移动到数组的最右侧。你只可以看到在滑动窗口内的 k 个数字。滑动窗口每次只向右移动一位
//。
//
// 返回滑动窗口中的最大值。
//
//
//
// 示例 1：
//
//
//输入：nums = [1,3,-1,-3,5,3,6,7], k = 3
//输出：[3,3,5,5,6,7]
//解释：
//滑动窗口的位置                最大值
//---------------               -----
//[1  3  -1] -3  5  3  6  7       3
// 1 [3  -1  -3] 5  3  6  7       3
// 1  3 [-1  -3  5] 3  6  7       5
// 1  3  -1 [-3  5  3] 6  7       5
// 1  3  -1  -3 [5  3  6] 7       6
// 1  3  -1  -3  5 [3  6  7]      7
//
//
// 示例 2：
//
//
//输入：nums = [1], k = 1
//输出：[1]
//
//
// 示例 3：
//
//
//输入：nums = [1,-1], k = 1
//输出：[1,-1]
//
//
// 示例 4：
//
//
//输入：nums = [9,11], k = 2
//输出：[11]
//
//
// 示例 5：
//
//
//输入：nums = [4,-2], k = 2
//输出：[4]
//
//
//
// 提示：
//
//
// 1 <= nums.length <= 10⁵
// -10⁴ <= nums[i] <= 10⁴
// 1 <= k <= nums.length
//
// Related Topics 队列 数组 滑动窗口 单调队列 堆（优先队列） 👍 1296 👎 0


import java.util.*;

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：优先队列
 * 解法2：单调双端队列
 * 解法3：分块+预处理  // undo
 * <p>
 * #Extend
 * 一点点变形 牛客 滑动窗口的最大值  https://www.nowcoder.com/practice/1624bc35a45c42c0bc17d17fa0cba788
 */
class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        return solution0(nums, k);
    }

    /**
     * 优先队列
     * 时间复杂度 O(nlog(k))
     * 空间复杂度 O(n)
     * #思路
     * 1.使用一个优先队列存放元素值和对应索引；
     * 2.每次移动时判断最大值的索引是否还在窗口内，如果不在，需要移除；
     */
    public int[] solution1(int[] nums, int k) {
        int n = nums.length;
        // 定义优先队列，大顶堆，相同的元素选择右边的
        PriorityQueue<int[]> queue = new PriorityQueue<>(new Comparator<int[]>() {
            @Override
            public int compare(int[] o1, int[] o2) {
                return o1[0] != o2[0] ? o2[0] - o1[0] : o2[1] - o1[1];
            }
        });

        // 初始化
        for (int i = 0; i < k; i++) {
            queue.offer(new int[]{nums[i], i});
        }

        int[] res = new int[n - k + 1];
        res[0] = queue.peek()[0];
        for (int i = k; i < n; i++) {
            queue.offer(new int[]{nums[i], i});
            // 当最大值不在滑动窗口内时需要移除
            while (queue.peek()[1] <= i - k) {
                queue.poll();
            }
            res[i - k + 1] = queue.peek()[0];
        }
        return res;
    }

    /**
     * 单调双端队列
     * 时间复杂度 O(n)
     * 空间复杂度 O(k)
     * #思路
     * 这里的队列是存索引，添加时维护一个单调递减的队列，队首元素为最大值，移动时注意判断队首元素是否在滑动窗口内；
     * 1.使用一个双端队列添加滑动窗口元素，保证队列的递减特性，从末尾添加，如果小于队尾元素则添加，否则删除队尾元素后添加；
     * 2.最大的元素索引在队首，每次添加元素判断队首是否还在滑动窗口内，不在的话需要删除队首元素；
     */
    public int[] solution2(int[] nums, int k) {
        int n = nums.length;
        Deque<Integer> deque = new LinkedList<>();
        for (int i = 0; i < k; i++) {
            while (!deque.isEmpty() && nums[i] >= nums[deque.peekLast()]) {     // 单调递减队列 注意这里是>=
                deque.pollLast();
            }
            deque.addLast(i);
        }
        int[] ans = new int[n - k + 1];
        ans[0] = nums[deque.peekFirst()];
        for (int i = k; i < n; i++) {
            while (!deque.isEmpty() && nums[i] >= nums[deque.peekLast()]) {
                deque.pollLast();
            }
            deque.addLast(i);

            // i-k+1 到 i的元素  i - (i -k +1) + 1 = k个元素
            while (deque.peekFirst() <= i - k) {        // 判断最大值是否还在窗口内
                deque.pollFirst();
            }
            ans[i - k + 1] = nums[deque.peekFirst()];
        }
        return ans;
    }

    public int[] solution0(int[] nums, int k) {
        int n = nums.length;
        Deque<Integer> deque = new LinkedList<>();
        for (int i = 0; i < k; i++) {
            while (!deque.isEmpty() && nums[i] >= nums[deque.peekLast()]) {
                deque.pollLast();
            }
            deque.addLast(i);
        }

        int[] ans = new int[n - k + 1];
        ans[0] = nums[deque.peekFirst()];
        for (int i = k; i < n; i++) {
            while (!deque.isEmpty() && nums[i] >= nums[deque.peekLast()]) {
                deque.pollLast();
            }
            deque.addLast(i);

            while (deque.peekFirst() <= i - k) {
                deque.pollFirst();
            }
            ans[i - k + 1] = nums[deque.peekFirst()];
        }

        return ans;
    }


}
//leetcode submit region end(Prohibit modification and deletion)
