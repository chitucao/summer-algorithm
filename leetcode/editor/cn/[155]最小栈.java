//设计一个支持 push ，pop ，top 操作，并能在常数时间内检索到最小元素的栈。
//
//
// push(x) —— 将元素 x 推入栈中。
// pop() —— 删除栈顶的元素。
// top() —— 获取栈顶元素。
// getMin() —— 检索栈中的最小元素。
//
//
//
//
// 示例:
//
// 输入：
//["MinStack","push","push","push","getMin","pop","top","getMin"]
//[[],[-2],[0],[-3],[],[],[],[]]
//
//输出：
//[null,null,null,null,-3,null,0,-2]
//
//解释：
//MinStack minStack = new MinStack();
//minStack.push(-2);
//minStack.push(0);
//minStack.push(-3);
//minStack.getMin();   --> 返回 -3.
//minStack.pop();
//minStack.top();      --> 返回 0.
//minStack.getMin();   --> 返回 -2.
//
//
//
//
// 提示：
//
//
// pop、top 和 getMin 操作总是在 非空栈 上调用。
//
// Related Topics 栈 设计 👍 1053 👎 0


import java.util.Objects;
import java.util.Stack;

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：两个栈
 */
class MinStack {


//    public MinStack() {
//
//    }
//
//    public void push(int val) {
//
//    }
//
//    public void pop() {
//
//    }
//
//    public int top() {
//
//    }
//
//    public int getMin() {
//
//    }

    /**
     * 解法1：两个栈
     * 思路
     * 利用两个栈，其中一条存储实际数据，其中一条存储最小数据；
     * 注意push的时候，如果有新的最小元素，需要加入到最小栈中；
     * 在pop的时候，如果出队的刚好是最小元素，需要从最小栈中移除
     */
//    private Stack<Integer> dataStack;
//    private Stack<Integer> minStack;
//
//    public MinStack() {
//        this.dataStack = new Stack<>();
//        this.minStack = new Stack<>();
//    }
//
//    public void push(int val) {
//        // push的时候，最小栈中维护栈顶的最小元素
//        if (dataStack.isEmpty() || val <= minStack.peek()) {
//            minStack.push(val);
//        }
//        dataStack.push(val);
//    }
//
//    public void pop() {
//        if (!dataStack.isEmpty()) {
//            // 这里注意stack中Integer是引用类型，常量池比较只保证-2^7到2^7 -1的数据
//            if (Objects.equals(dataStack.pop(), minStack.peek())) {
//                minStack.pop();
//            }
//        }
//    }
//
//    public int top() {
//        return dataStack.peek();
//    }
//
//    public int getMin() {
//        return minStack.peek();
//    }


    Stack<Integer> dataStack;
    Stack<Integer> minStack;

    public MinStack() {
        dataStack = new Stack<>();
        minStack = new Stack<>();
    }

    public void push(int val) {
        dataStack.push(val);
        if (minStack.isEmpty() || val <= minStack.peek()) {
            minStack.push(val);
        }
    }

    public void pop() {
        if (dataStack.isEmpty()) {
            return;
        }
        if (Objects.equals(dataStack.pop(), minStack.peek())) {
            minStack.pop();
        }
    }

    public int top() {
        return dataStack.peek();
    }

    public int getMin() {
        return minStack.peek();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(val);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */
//leetcode submit region end(Prohibit modification and deletion)
