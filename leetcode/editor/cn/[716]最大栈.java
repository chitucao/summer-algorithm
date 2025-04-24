//设计一个最大栈数据结构，既支持栈操作，又支持查找栈中最大元素。 
//
// 实现 MaxStack 类： 
//
// 
// MaxStack() 初始化栈对象 
// void push(int x) 将元素 x 压入栈中。 
// int pop() 移除栈顶元素并返回这个元素。 
// int top() 返回栈顶元素，无需移除。 
// int peekMax() 检索并返回栈中最大元素，无需移除。 
// int popMax() 检索并返回栈中最大元素，并将其移除。如果有多个最大元素，只要移除 最靠近栈顶 的那个。 
// 
//
// 
//
// 示例： 
//
// 
//输入
//["MaxStack", "push", "push", "push", "top", "popMax", "top", "peekMax", "pop",
// "top"]
//[[], [5], [1], [5], [], [], [], [], [], []]
//输出
//[null, null, null, null, 5, 5, 1, 5, 1, 5]
//
//解释
//MaxStack stk = new MaxStack();
//stk.push(5);   // [5] - 5 既是栈顶元素，也是最大元素
//stk.push(1);   // [5, 1] - 栈顶元素是 1，最大元素是 5
//stk.push(5);   // [5, 1, 5] - 5 既是栈顶元素，也是最大元素
//stk.top();     // 返回 5，[5, 1, 5] - 栈没有改变
//stk.popMax();  // 返回 5，[5, 1] - 栈发生改变，栈顶元素不再是最大元素
//stk.top();     // 返回 1，[5, 1] - 栈没有改变
//stk.peekMax(); // 返回 5，[5, 1] - 栈没有改变
//stk.pop();     // 返回 1，[5] - 此操作后，5 既是栈顶元素，也是最大元素
//stk.top();     // 返回 5，[5] - 栈没有改变
// 
//
// 
//
// 提示： 
//
// 
// -10⁷ <= x <= 10⁷ 
// 最多调用 10⁴ 次 push、pop、top、peekMax 和 popMax 
// 调用 pop、top、peekMax 或 popMax 时，栈中 至少存在一个元素 
// 
//
// 
//
// 进阶： 
//
// 
// 试着设计解决方案：调用 top 方法的时间复杂度为 O(1) ，调用其他方法的时间复杂度为 O(logn) 。 
// 
//
// Related Topics 栈 设计 链表 双向链表 有序集合 👍 111 👎 0


import java.util.*;

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：双栈
 * 解法2：平衡树+双向链表
 */
class MaxStack {

//    public MaxStack() {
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
//    public int peekMax() {
//
//    }
//
//    public int popMax() {
//
//    }

    /**
     * 双栈
     * 时间复杂度 popMax：O(n) 其他：O(1)
     * 空间复杂度 O(n)
     * #思路
     * 维护一个最大栈，总是同步存储当前的最大元素
     * popMax的时候同步找到最大元素，并将这个元素后的元素放到一个临时栈维护，后面再添加
     */
//    Stack<Integer> dataStack;
//    Stack<Integer> maxStack;    // 每次push都会增加元素，并且总是当前最大的元素
//
//    public MaxStack() {
//        dataStack = new Stack<>();
//        maxStack = new Stack<>();
//    }
//
//    public void push(int x) {
//        int max = (maxStack.isEmpty() || x > maxStack.peek()) ? x : maxStack.peek();
//        maxStack.push(max);
//        dataStack.push(x);
//    }
//
//    public int pop() {
//        maxStack.pop();
//        return dataStack.pop();
//    }
//
//    public int top() {
//        return dataStack.peek();
//    }
//
//    public int peekMax() {
//        return maxStack.peek();
//    }
//
//    public int popMax() {
//        // 存储最大元素之后添加的元素
//        Stack<Integer> buffer = new Stack<>();
//        while (!Objects.equals(maxStack.peek(), dataStack.peek())) {
//            buffer.push(pop());
//        }
//
//        int max = pop();  // 最大元素出栈
//
//        // 添加回来
//        while (!buffer.isEmpty()) {
//            push(buffer.pop());
//        }
//
//        return max;
//    }

    /**
     * 平衡树+双向链表
     * 时间复杂度 top：O(1)   其他：O(logn)
     * 空间复杂度 O(n)
     * #思路
     * 平衡树用于排序和快速获取元素，双向链表用于快速添加和删除
     */
    DLinkedList dLinkedList;
    TreeMap<Integer, List<Node>> treeMap;   // 这里如果改成大顶堆，peekMax是不是会更快？

    public MaxStack() {
        dLinkedList = new DLinkedList();
        treeMap = new TreeMap<Integer, List<Node>>();
    }

    public void push(int x) {
        Node newNode = dLinkedList.add(x);

        // 维护treeMap
        if (!treeMap.containsKey(newNode.key)) {
            treeMap.put(newNode.key, new ArrayList<>());
        }
        treeMap.get(newNode.key).add(newNode);
    }

    public int pop() {
        int key = dLinkedList.pop();

        // 维护treeMap
        List<Node> nodes = treeMap.get(key);
        nodes.remove(nodes.size() - 1);
        if (nodes.isEmpty()) {
            treeMap.remove(key);
        }
        return key;
    }

    public int top() {
        return dLinkedList.peek();
    }

    public int peekMax() {
        return treeMap.lastKey();   // 最大的key，相对的有firstKey方法获取最小的key
    }

    public int popMax() {
        int max = treeMap.lastKey();

        List<Node> nodes = treeMap.get(max);
        Node maxNode = nodes.get(nodes.size() - 1);
        dLinkedList.unlink(maxNode);

        nodes.remove(maxNode);
        if (nodes.isEmpty()) {
            treeMap.remove(maxNode.key);
        }

        return max;
    }

    // 关注自己的操作就可以，主要有add、pop、peek、unlink方法
    class DLinkedList {
        Node head;
        Node tail;

        public DLinkedList() {
            head = new Node();
            tail = new Node();
            head.next = tail;
            tail.prev = head;
        }

        // 添加
        // 添加到末尾
        // 这里注意返回该元素，可以方便treeMap的后续操作
        public Node add(int key) {
            Node newNode = new Node(key);
            newNode.prev = tail.prev;
            newNode.next = tail;

            tail.prev = tail.prev.next = newNode;   // 牛皮一点？
            return newNode;
        }

        // 弹出
        // 从末尾删除
        public int pop() {
            return unlink(tail.prev).key;
        }

        public int peek() {
            return tail.prev.key;
        }

        // 删除一个节点
        // 这里注意返回该元素，可以方便pop方法调用
        public Node unlink(Node node) {
            node.prev.next = node.next;
            node.next.prev = node.prev;
            return node;
        }


    }


    class Node {
        int key;
        Node prev, next;

        public Node() {
        }

        public Node(int key) {
            this.key = key;
        }
    }
}

/**
 * Your MaxStack object will be instantiated and called as such:
 * MaxStack obj = new MaxStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.peekMax();
 * int param_5 = obj.popMax();
 */
//leetcode submit region end(Prohibit modification and deletion)
