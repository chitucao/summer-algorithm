//中位数是有序列表中间的数。如果列表长度是偶数，中位数则是中间两个数的平均值。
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
// 示例：
//
// addNum(1)
//addNum(2)
//findMedian() -> 1.5
//addNum(3)
//findMedian() -> 2
//
// 进阶:
//
//
// 如果数据流中所有整数都在 0 到 100 范围内，你将如何优化你的算法？
// 如果数据流中 99% 的整数都在 0 到 100 范围内，你将如何优化你的算法？
//
// Related Topics 设计 双指针 数据流 排序 堆（优先队列） 👍 645 👎 0


import java.util.PriorityQueue;
import java.util.Queue;

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：大顶堆 + 小顶堆
 */
class MedianFinder {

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
//    Queue<Integer> A, B;
//
//    public MedianFinder() {
//        A = new PriorityQueue<>();  // 小顶堆  较大一半
//        B = new PriorityQueue<>((x, y) -> (y - x));  //大顶堆  较小一半
//    }
//
//    public void addNum(int num) {
//        if (A.size() == B.size()) {
//            B.add(num);
//            A.add(B.poll());
//        } else {
//            A.add(num);
//            B.add(A.poll());
//        }
//    }
//
//    public double findMedian() {
//        return A.size() != B.size() ? A.peek() : (A.peek() + B.peek()) / 2.0;
//    }

    PriorityQueue<Integer> minHeap;
    PriorityQueue<Integer> maxHeap;

    public MedianFinder() {
        minHeap = new PriorityQueue<>();
        maxHeap = new PriorityQueue<>((x, y) -> y - x);
    }

    public void addNum(int num) {
        if (minHeap.size() == maxHeap.size()) {
            maxHeap.add(num);
            minHeap.add(maxHeap.poll());
        } else {
            minHeap.add(num);
            maxHeap.add(minHeap.poll());
        }
    }

    public double findMedian() {
        return minHeap.size() == maxHeap.size() ? (minHeap.peek() + maxHeap.peek()) / 2.0 : minHeap.peek();
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */
//leetcode submit region end(Prohibit modification and deletion)
