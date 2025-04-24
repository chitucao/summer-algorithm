//定义栈的数据结构，请在该类型中实现一个能够得到栈的最小元素的 min 函数在该栈中，调用 min、push 及 pop 的时间复杂度都是 O(1)。 
//
// 
//
// 示例: 
//
// MinStack minStack = new MinStack();
//minStack.push(-2);
//minStack.push(0);
//minStack.push(-3);
//minStack.min();   --> 返回 -3.
//minStack.pop();
//minStack.top();      --> 返回 0.
//minStack.min();   --> 返回 -2.
// 
//
// 
//
// 提示： 
//
// 
// 各函数的调用总次数不超过 20000 次 
// 
//
// 
//
// 注意：本题与主站 155 题相同：https://leetcode-cn.com/problems/min-stack/ 
// Related Topics 栈 设计 👍 286 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.LinkedList;
import java.util.Objects;
import java.util.Stack;

/**
 * 解法1：数据栈+最小栈
 */
class MinStack {

//    /** initialize your data structure here. */
//    public MinStack() {
//
//    }
//
//    public void push(int x) {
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
//    public int min() {
//
//    }

    /**
     * 解法1：数据栈+最小栈
     * #思路
     * 1.最小栈存储最小元素，一种情况是初始插入，一种是后续比较小（小于等于）插入；
     * 2.注意出栈时，判断数据栈的元素和最小栈的元素是否相等，如果相等，最小栈元素也需要出栈；
     */
    Stack<Integer> dataStack = new Stack<>();
    Stack<Integer> minStack = new Stack<>();

    public MinStack() {

    }

    public void push(int x) {
        // 为空或者更小(注意是小于等于)
        if (dataStack.isEmpty() || x <= minStack.peek()) {
            minStack.push(x);
        }
        dataStack.push(x);
    }

    public void pop() {
        if (!dataStack.isEmpty()) {
            // 相同元素最小栈也需要出栈
            // 注意这里是包装元素，比较大小需要注意
            if (Objects.equals(dataStack.pop(), minStack.peek())) {
                minStack.pop();
            }
        }

    }

    public int top() {
        return dataStack.peek();
    }

    public int min() {
        return minStack.peek();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(x);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.min();
 */
//leetcode submit region end(Prohibit modification and deletion)
