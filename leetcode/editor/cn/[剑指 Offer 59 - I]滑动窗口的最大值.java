//给定一个数组 nums 和滑动窗口的大小 k，请找出所有滑动窗口里的最大值。 
//
// 示例: 
//
// 输入: nums = [1,3,-1,-3,5,3,6,7], 和 k = 3
//输出: [3,3,5,5,6,7] 
//解释: 
//
//  滑动窗口的位置                最大值
//---------------               -----
//[1  3  -1] -3  5  3  6  7       3
// 1 [3  -1  -3] 5  3  6  7       3
// 1  3 [-1  -3  5] 3  6  7       5
// 1  3  -1 [-3  5  3] 6  7       5
// 1  3  -1  -3 [5  3  6] 7       6
// 1  3  -1  -3  5 [3  6  7]      7 
//
// 
//
// 提示： 
//
// 你可以假设 k 总是有效的，在输入数组不为空的情况下，1 ≤ k ≤ 输入数组的大小。 
//
// 注意：本题与主站 239 题相同：https://leetcode-cn.com/problems/sliding-window-maximum/ 
// Related Topics 队列 滑动窗口 单调队列 堆（优先队列） 👍 395 👎 0


import java.util.Comparator;
import java.util.Deque;
import java.util.LinkedList;
import java.util.PriorityQueue;

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：优先队列
 * 解法2：单调双端队列
 * 解法3：分块+预处理  // undo
 * <p>
 * #Tip
 * 注意这里的测试用例有k=0的情况
 */
class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        return solution1(nums, k);
    }

    /**
     * 优先队列
     * 时间复杂度 O(nlog(n))
     * 空间复杂度 O(n)
     * #思路
     * 1.使用一个优先队列存放元素值和对应索引；
     * 2.每次移动时判断最大值的索引是否还在窗口内，如果不在，需要移除；
     */
    public int[] solution1(int[] nums, int k) {
        if (k == 0) {
            return new int[0];
        }

        int n = nums.length;
        PriorityQueue<int[]> pq = new PriorityQueue<int[]>(new Comparator<int[]>() {
            public int compare(int[] pair1, int[] pair2) {
                return pair1[0] != pair2[0] ? pair2[0] - pair1[0] : pair2[1] - pair1[1];
            }
        });
        for (int i = 0; i < k; ++i) {
            pq.offer(new int[]{nums[i], i});
        }
        int[] ans = new int[n - k + 1];
        ans[0] = pq.peek()[0];
        for (int i = k; i < n; ++i) {
            pq.offer(new int[]{nums[i], i});
            while (pq.peek()[1] <= i - k) {
                pq.poll();
            }
            ans[i - k + 1] = pq.peek()[0];
        }
        return ans;
    }

    /**
     * 单调双端队列
     * 时间复杂度 O(n)
     * 空间复杂度 O(k)
     * #思路
     * 1.使用一个双端队列添加滑动窗口元素，保证队列的递减特性，从末尾添加，如果小于队尾元素则添加，否则删除队尾元素后添加；
     * 2.最大的元素索引在队首，每次添加元素判断队首是否还在滑动窗口内，不在的话需要删除队首元素；
     */
    public int[] solution2(int[] nums, int k) {
        if (k == 0) {
            return new int[0];
        }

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
