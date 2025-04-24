//设计实现双端队列。 
//你的实现需要支持以下操作： 
//
// 
// MyCircularDeque(k)：构造函数,双端队列的大小为k。 
// insertFront()：将一个元素添加到双端队列头部。 如果操作成功返回 true。 
// insertLast()：将一个元素添加到双端队列尾部。如果操作成功返回 true。 
// deleteFront()：从双端队列头部删除一个元素。 如果操作成功返回 true。 
// deleteLast()：从双端队列尾部删除一个元素。如果操作成功返回 true。 
// getFront()：从双端队列头部获得一个元素。如果双端队列为空，返回 -1。 
// getRear()：获得双端队列的最后一个元素。 如果双端队列为空，返回 -1。 
// isEmpty()：检查双端队列是否为空。 
// isFull()：检查双端队列是否满了。 
// 
//
// 示例： 
//
// MyCircularDeque circularDeque = new MycircularDeque(3); // 设置容量大小为3
//circularDeque.insertLast(1);			        // 返回 true
//circularDeque.insertLast(2);			        // 返回 true
//circularDeque.insertFront(3);			        // 返回 true
//circularDeque.insertFront(4);			        // 已经满了，返回 false
//circularDeque.getRear();  				// 返回 2
//circularDeque.isFull();				        // 返回 true
//circularDeque.deleteLast();			        // 返回 true
//circularDeque.insertFront(4);			        // 返回 true
//circularDeque.getFront();				// 返回 4
//  
//
// 
//
// 提示： 
//
// 
// 所有值的范围为 [1, 1000] 
// 操作次数的范围为 [1, 1000] 
// 请不要使用内置的双端队列库。 
// 
// Related Topics 设计 队列 数组 链表 👍 103 👎 0


import top.dennyfly.algorithm.recursion.Factorial;

import java.lang.annotation.Target;
import java.util.Arrays;

//leetcode submit region begin(Prohibit modification and deletion)
class MyCircularDeque {

//    public MyCircularDeque(int k) {
//
//    }
//
//    public boolean insertFront(int value) {
//
//    }
//
//    public boolean insertLast(int value) {
//
//    }
//
//    public boolean deleteFront() {
//
//    }
//
//    public boolean deleteLast() {
//
//    }
//
//    public int getFront() {
//
//    }
//
//    public int getRear() {
//
//    }
//
//    public boolean isEmpty() {
//
//    }
//
//    public boolean isFull() {
//
//    }


    // 基于普通固定数组实现，会超时
/*    private int[] data;
    private int size;

    public MyCircularDeque(int k) {
        this.size = 0;
        this.data = new int[k];
    }

    public boolean insertFront(int value) {
        return add(0, value);
    }

    public boolean insertLast(int value) {
        return add(size, value);
    }

    public boolean deleteFront() {
        return delete(0);
    }

    public boolean deleteLast() {
        return delete(size-1);
    }

    public int getFront() {
        if(isEmpty()){
            return -1;
        }
        return data[0];
    }

    public int getRear() {
        if(isEmpty()){
            return -1;
        }
        return data[size-1];
    }

    public boolean isEmpty() {
        return size==0;
    }

    public boolean isFull() {
        return size == data.length;
    }

    private boolean delete(int index) {
        System.out.println(Arrays.toString(data));

        if (size == 0) {
            return false;
        }

        for (int i = index; i < size-1; i++) {
            data[i] = data[i + 1];
        }

        size--;
        return true;
    }

    private boolean add(int index, int value) {
        System.out.println(Arrays.toString(data));

        if (size == data.length) {
            return false;
        }

        for (int i = size; i > index; i--) {
            data[i] = data[i - 1];
        }

        data[index] = value;
        size++;


        return true;
    }*/


    // 基于循环数组实现
    /*private int front;
    private int rear; // 注意rear不存储数据,rear-1下标才是末尾的元素
    private int[] data;


    public MyCircularDeque(int k) {
        this.front = this.rear = 0;
        this.data = new int[k + 1];
    }

    public boolean insertFront(int value) {
        if (isFull()) {
            return false;
        }
        front = (front + data.length - 1) % data.length;
        data[front] = value;
        return true;
    }

    public boolean insertLast(int value) {
        if (isFull()) {
            return false;
        }
        data[rear] = value;
        rear = (rear + 1) % data.length;
        return true;
    }

    public boolean deleteFront() {
        if (isEmpty()) {
            return false;
        }
        front = (front + 1) % data.length;
        return true;
    }

    public boolean deleteLast() {
        if (isEmpty()) {
            return false;
        }
        rear = (rear - 1 + data.length) % data.length;
        return true;
    }

    public int getFront() {
        if (isEmpty()) {
            return -1;
        }
        return data[front];
    }

    public int getRear() {
        if (isEmpty()) {
            return -1;
        }
        return data[(rear - 1 + data.length) % data.length];
    }

    public boolean isEmpty() {
        return front == rear;
    }

    public boolean isFull() {
        return (rear + 1) % data.length == front;
    }*/

}

/**
 * Your MyCircularDeque object will be instantiated and called as such:
 * MyCircularDeque obj = new MyCircularDeque(k);
 * boolean param_1 = obj.insertFront(value);
 * boolean param_2 = obj.insertLast(value);
 * boolean param_3 = obj.deleteFront();
 * boolean param_4 = obj.deleteLast();
 * int param_5 = obj.getFront();
 * int param_6 = obj.getRear();
 * boolean param_7 = obj.isEmpty();
 * boolean param_8 = obj.isFull();
 */
//leetcode submit region end(Prohibit modification and deletion)
