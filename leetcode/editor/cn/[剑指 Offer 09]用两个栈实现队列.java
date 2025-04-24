//用两个栈实现一个队列。队列的声明如下，请实现它的两个函数 appendTail 和 deleteHead ，分别完成在队列尾部插入整数和在队列头部删除整数的
//功能。(若队列中没有元素，deleteHead 操作返回 -1 )
//
//
//
// 示例 1：
//
// 输入：
//["CQueue","appendTail","deleteHead","deleteHead"]
//[[],[3],[],[]]
//输出：[null,null,3,-1]
//
//
// 示例 2：
//
// 输入：
//["CQueue","deleteHead","appendTail","appendTail","deleteHead","deleteHead"]
//[[],[],[5],[2],[],[]]
//输出：[null,-1,null,null,5,2]
//
//
// 提示：
//
//
// 1 <= values <= 10000
// 最多会对 appendTail、deleteHead 进行 10000 次调用
//
// Related Topics 栈 设计 队列 👍 444 👎 0


import top.dennyfly.datastructure.L03_Stacks_and_Queues.C01_stack.Stack;

import java.util.Stack;

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：双栈
 */
class CQueue {

//    public CQueue() {
//
//    }
//
//    public void appendTail(int value) {
//
//    }
//
//    public int deleteHead() {
//
//    }

//    /**
//     * 双栈
//     * 时间复杂度 O(1)  删除时均摊时间复杂度，每个元素顶多被弹入弹出一次
//     * 空间复杂度 O(n)
//     */
//    private Stack<Integer> stack1 = new Stack<>();
//    private Stack<Integer> stack2 = new Stack<>();
//
//    public CQueue() {
//
//    }
//
//    public void appendTail(int value) {
//        stack1.push(value);
//    }
//
//    public int deleteHead() {
//        if (stack2.isEmpty()) {
//            while (!stack1.isEmpty()) {
//                stack2.push(stack1.pop());
//            }
//        }
//        if (stack2.isEmpty()) {
//            return -1;
//        } else {
//            return stack2.pop();
//        }
//    }

    Stack<Integer> stack1;
    Stack<Integer> stack2;

    public CQueue() {
        stack1 = new Stack<>();
        stack2 = new Stack<>();
    }

    public void appendTail(int value) {
        stack1.push(value);
    }

    public int deleteHead() {
        if (stack2.isEmpty()) {
            while (!stack1.isEmpty()) {
                stack2.push(stack1.pop());
            }
        }
        if (stack2.isEmpty()) {
            return -1;
        } else {
            return stack2.pop();
        }
    }
}

/**
 * Your CQueue object will be instantiated and called as such:
 * CQueue obj = new CQueue();
 * obj.appendTail(value);
 * int param_2 = obj.deleteHead();
 */
//leetcode submit region end(Prohibit modification and deletion)
