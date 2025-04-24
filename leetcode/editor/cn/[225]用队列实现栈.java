//请你仅使用两个队列实现一个后入先出（LIFO）的栈，并支持普通栈的全部四种操作（push、top、pop 和 empty）。
//
// 实现 MyStack 类：
//
//
// void push(int x) 将元素 x 压入栈顶。
// int pop() 移除并返回栈顶元素。
// int top() 返回栈顶元素。
// boolean empty() 如果栈是空的，返回 true ；否则，返回 false 。
//
//
//
//
// 注意：
//
//
// 你只能使用队列的基本操作 —— 也就是 push to back、peek/pop from front、size 和 is empty 这些操作。
// 你所使用的语言也许不支持队列。 你可以使用 list （列表）或者 deque（双端队列）来模拟一个队列 , 只要是标准的队列操作即可。
//
//
//
//
// 示例：
//
//
//输入：
//["MyStack", "push", "push", "top", "pop", "empty"]
//[[], [1], [2], [], [], []]
//输出：
//[null, null, null, 2, 2, false]
//
//解释：
//MyStack myStack = new MyStack();
//myStack.push(1);
//myStack.push(2);
//myStack.top(); // 返回 2
//myStack.pop(); // 返回 2
//myStack.empty(); // 返回 False
//
//
//
//
// 提示：
//
//
// 1 <= x <= 9
// 最多调用100 次 push、pop、top 和 empty
// 每次调用 pop 和 top 都保证栈不为空
//
//
//
//
// 进阶：你能否仅用一个队列来实现栈。
//
// Related Topics 栈 设计 队列 👍 562 👎 0


import java.util.LinkedList;
import java.util.Queue;

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：两个队列
 * 解法2：一个队列
 */
class MyStack {

//    public MyStack() {
//
//    }
//
//    public void push(int x) {
//
//    }
//
//    public int pop() {
//
//    }
//
//    public int top() {
//
//    }
//
//    public boolean empty() {
//
//    }

    /**
     * 两个队列
     * 时间复杂度 push：O(n) pop：O(1) peek：O(1)
     * 空间复杂度 O(n)
     * <p>
     * #思路
     * 使用queue2作为辅助队列，queue1作为数据队列
     * 每次增加元素放入queue2，然后将queue1的元素出队到queue2，然后交换queue1和queue2
     */
//    Queue<Integer> queue1;
//    Queue<Integer> queue2;
//
//    public MyStack() {
//        queue1 = new LinkedList<>();
//        queue2 = new LinkedList<>();
//    }
//
//    public void push(int x) {
//        queue2.add(x);
//        while (!queue1.isEmpty()) {
//            queue2.add(queue1.poll());
//        }
//        Queue temp = queue1;
//        queue1 = queue2;
//        queue2 = temp;
//    }
//
//    public int pop() {
//        return queue1.poll();
//    }
//
//    public int top() {
//        return queue1.peek();
//    }
//
//    public boolean empty() {
//        return queue1.isEmpty();
//    }

    /**
     * 一个队列
     * 时间复杂度 push：O(n) pop：O(1) peek：O(1)
     * 空间复杂度 O(n)
     * <p>
     * #思路
     * 新增一个元素到队列尾部，然后将新元素前面的所有元素出队加入队列
     */
//    Queue<Integer> queue;
//
//    public MyStack() {
//        queue = new LinkedList();
//    }
//
//    // 相当于一次循环队列
//    public void push(int x) {
//        int n = queue.size();
//        queue.add(x);
//        for (int i = 0; i < n; i++) {
//            queue.add(queue.poll());
//        }
//    }
//
//    public int pop() {
//        return queue.poll();
//    }
//
//    public int top() {
//        return queue.peek();
//    }
//
//    public boolean empty() {
//        return queue.isEmpty();
//    }


    Queue<Integer> queue;

    public MyStack() {
        queue = new LinkedList<>();
    }

    public void push(int x) {
        int n = queue.size();
        queue.add(x);
        for (int i = 0; i < n; i++) {
            queue.add(queue.poll());
        }
    }

    public int pop() {
        return queue.poll();
    }

    public int top() {
        return queue.peek();
    }

    public boolean empty() {
        return queue.isEmpty();
    }


}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */
//leetcode submit region end(Prohibit modification and deletion)
