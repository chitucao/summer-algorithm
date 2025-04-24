//如何得到一个数据流中的中位数？如果从数据流中读出奇数个数值，那么中位数就是所有数值排序之后位于中间的数值。如果从数据流中读出偶数个数值，那么中位数就是所有数
//值排序之后中间两个数的平均值。 
//
// 例如， 
//
// [2,3,4] 的中位数是 3 
//
// [2,3] 的中位数是 (2 + 3) / 2 = 2.5 
//
// 设计一个支持以下两种操作的数据结构： 
//
// 
// void addNum(int num) - 从数据流中添加一个整数到数据结构中。 
// double findMedian() - 返回目前所有元素的中位数。 
// 
//
// 示例 1： 
//
// 输入：
//["MedianFinder","addNum","addNum","findMedian","addNum","findMedian"]
//[[],[1],[2],[],[3],[]]
//输出：[null,null,null,1.50000,null,2.00000]
// 
//
// 示例 2： 
//
// 输入：
//["MedianFinder","addNum","findMedian","addNum","findMedian"]
//[[],[2],[],[3],[]]
//输出：[null,null,2.00000,null,2.50000] 
//
// 
//
// 限制： 
//
// 
// 最多会对 addNum、findMedian 进行 50000 次调用。 
// 
//
// 注意：本题与主站 295 题相同：https://leetcode-cn.com/problems/find-median-from-data-
//stream/ 
// Related Topics 设计 双指针 数据流 排序 堆（优先队列） 👍 257 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.PriorityQueue;
import java.util.Queue;

/**
 * 解法1：大顶堆 + 小顶堆
 */
class MedianFinder {

//    /**
//     * initialize your data structure here.
//     */
//    public MedianFinder() {
//
//    }
//
//    public void addNum(int num) {
//
//    }
//
//    public double findMedian() {
//
//    }

    /**
     * 两个优先队列 大顶堆+小顶堆
     * 时间复杂度 O(log(n))  获取O(1)，插入弹出O(log(n))
     * 空间复杂度 O(n)
     * #思路
     * 1.小顶堆A存放较大的一半元素，目前偶数时先放入B再放入A；
     * 2.大顶堆B存放较小的一半元素，目前奇数时先放入A再放入B；
     * a.m=n，偶数时堆顶两个A+B/2
     * b.m/=n，奇数时为A的堆顶元素；
     */
    Queue<Integer> A, B;

    public MedianFinder() {
        A = new PriorityQueue<>();  // 小顶堆  较大一半
        B = new PriorityQueue<>((x, y) -> (y - x));  //大顶堆  较小一半
    }

    public void addNum(int num) {
        if (A.size() == B.size()) {
            B.add(num);
            A.add(B.poll());
        } else {
            A.add(num);
            B.add(A.poll());
        }
    }

    public double findMedian() {
        return A.size() != B.size() ? A.peek() : (A.peek() + B.peek()) / 2.0;
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */
//leetcode submit region end(Prohibit modification and deletion)
