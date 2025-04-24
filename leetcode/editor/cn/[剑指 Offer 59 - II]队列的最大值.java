//请定义一个队列并实现函数 max_value 得到队列里的最大值，要求函数max_value、push_back 和 pop_front 的均摊时间复杂度都
//是O(1)。 
//
// 若队列为空，pop_front 和 max_value 需要返回 -1 
//
// 示例 1： 
//
// 输入: 
//["MaxQueue","push_back","push_back","max_value","pop_front","max_value"]
//[[],[1],[2],[],[],[]]
//输出: [null,null,null,2,1,2]
// 
//
// 示例 2： 
//
// 输入: 
//["MaxQueue","pop_front","max_value"]
//[[],[],[]]
//输出: [null,-1,-1]
// 
//
// 
//
// 限制： 
//
// 
// 1 <= push_back,pop_front,max_value的总操作数 <= 10000 
// 1 <= value <= 10^5 
// 
// Related Topics 设计 队列 单调队列 👍 324 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

/**
 * 解法1：普通队列
 * 解法2：单调双端队列
 */
class MaxQueue {

//    public MaxQueue() {
//
//    }
//
//    public int max_value() {
//
//    }
//
//    public void push_back(int value) {
//
//    }
//
//    public int pop_front() {
//
//    }

    /**
     * 普通队列
     * 时间复杂度 添加取出O(1),获取最大值O(n)
     * 空间复杂度 O(n)
     * #思路
     * 1.定长数组（长度足够完成这次测试用例），使用start、end维护头尾指针；
     * 2.添加时end++，去除时begin++；
     */
//    int begin = 0, end = 0;
//    int[] data = new int[20000];
//
//    public MaxQueue() {
//
//    }
//
//    public int max_value() {
//        if (begin == end) {
//            return -1;
//        }
//        int ans = -1;
//        for (int i = begin; i <= end; i++) {
//            ans = Math.max(ans, data[i]);
//        }
//        return ans;
//    }
//
//    public void push_back(int value) {
//        data[end++] = value;
//    }
//
//    public int pop_front() {
//        if (begin == end) {
//            return -1;
//        }
//        return data[begin++];
//    }


    /**
     * 单调双端队列
     * 时间复杂度 O(1) 添加（均摊）、取出（均摊）、获取
     * 空间复杂度 O(n)
     * #思路
     * 1.使用两个队列，一个普通队列记录所有元素的值（用于front操作），一个双端队列末尾添加元素时删除前面比他小的元素，保持单调递减；
     * 2.获取最大值直接从双端队列的头部获取；
     * 3.添加元素时，双端队列需要移除前面比他小的元素；
     * 4.取出元素时，从普通队列头部获取，并且判断是否是最大元素从而从双端队列中移除
     */
    Queue<Integer> queue = new LinkedList();
    Deque<Integer> deque = new LinkedList();

    public MaxQueue() {

    }

    public int max_value() {
        if (deque.isEmpty()) {
            return -1;
        }
        return deque.peekFirst();
    }

    public void push_back(int value) {
        while (!deque.isEmpty() && deque.peekLast() < value) {
            deque.pollLast();
        }
        deque.addLast(value);
        queue.add(value);
    }

    public int pop_front() {
        if (queue.isEmpty()) {
            return -1;
        }
        int ans = queue.poll();
        if (ans == deque.peekFirst()) {
            deque.pollFirst();
        }
        return ans;
    }
}

/**
 * Your MaxQueue object will be instantiated and called as such:
 * MaxQueue obj = new MaxQueue();
 * int param_1 = obj.max_value();
 * obj.push_back(value);
 * int param_3 = obj.pop_front();
 */
//leetcode submit region end(Prohibit modification and deletion)
