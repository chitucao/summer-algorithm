//请你设计并实现一个满足 LRU (最近最少使用) 缓存 约束的数据结构。
//
// 实现 LRUCache 类：
//
//
//
//
// LRUCache(int capacity) 以 正整数 作为容量 capacity 初始化 LRU 缓存
// int get(int key) 如果关键字 key 存在于缓存中，则返回关键字的值，否则返回 -1 。
// void put(int key, int value) 如果关键字 key 已经存在，则变更其数据值 value ；如果不存在，则向缓存中插入该组
//key-value 。如果插入操作导致关键字数量超过 capacity ，则应该 逐出 最久未使用的关键字。
//
//
// 函数 get 和 put 必须以 O(1) 的平均时间复杂度运行。
//
//
//
//
//
// 示例：
//
//
//输入
//["LRUCache", "put", "put", "get", "put", "get", "put", "get", "get", "get"]
//[[2], [1, 1], [2, 2], [1], [3, 3], [2], [4, 4], [1], [3], [4]]
//输出
//[null, null, null, 1, null, -1, null, -1, 3, 4]
//
//解释
//LRUCache lRUCache = new LRUCache(2);
//lRUCache.put(1, 1); // 缓存是 {1=1}
//lRUCache.put(2, 2); // 缓存是 {1=1, 2=2}
//lRUCache.get(1);    // 返回 1
//lRUCache.put(3, 3); // 该操作会使得关键字 2 作废，缓存是 {1=1, 3=3}
//lRUCache.get(2);    // 返回 -1 (未找到)
//lRUCache.put(4, 4); // 该操作会使得关键字 1 作废，缓存是 {4=4, 3=3}
//lRUCache.get(1);    // 返回 -1 (未找到)
//lRUCache.get(3);    // 返回 3
//lRUCache.get(4);    // 返回 4
//
//
//
//
// 提示：
//
//
// 1 <= capacity <= 3000
// 0 <= key <= 10000
// 0 <= value <= 10⁵
// 最多调用 2 * 10⁵ 次 get 和 put
//
// Related Topics 设计 哈希表 链表 双向链表 👍 1900 👎 0

//leetcode submit region begin(Prohibit modification and deletion)
/**
 * 解法1：使用内置的数据结构
 * 解法2：双向链表+哈希表
 */
//class LRUCache extends LinkedHashMap<Integer, Integer> {
//
//    private int capacity;
//
//    public LRUCache(int capacity) {
//        super(capacity, 0.75F, true);
//        this.capacity = capacity;
//    }
//
//    public int get(int key) {
//        return super.getOrDefault(key, -1);
//    }
//
//    public void put(int key, int value) {
//        super.put(key, value);
//    }
//
//    @Override
//    protected boolean removeEldestEntry(Map.Entry<Integer, Integer> eldest) {
//        return size() > capacity;
//    }
//}

import java.util.Map;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

/**
 * 解法1：双向链表+哈希表
 */
class LRUCache {

//    public LRUCache(int capacity) {
//
//    }
//
//    public int get(int key) {
//
//    }
//
//    public void put(int key, int value) {
//
//    }

//    /**
//     * 双向链表+哈希表
//     * 时间复杂度 O(1)
//     * 空间复杂度 O(n)  n表示capacity的的大小（链表和hash表的长度）
//     * #思路
//     * 注意put时添加到hash表或者淘汰时从hash表删除
//     * 双向链表的操作 初始化、删除x2、添加x4、删除末尾
//     * 1.双向链表添加节点 顺序：当前节点的头、尾指向、后一个节点的prev指向，前一个节点的next指向；
//     * 2.双向链表删除节点 顺序：前一个节点的next指向，后一个节点的prev指向
//     */
//    class DLinkedNode {
//        int key;
//        int value;
//        DLinkedNode prev;
//        DLinkedNode next;
//
//        public DLinkedNode() {
//        }
//
//        public DLinkedNode(int key, int value) {
//            this.key = key;
//            this.value = value;
//        }
//    }
//
//    int capacity;
//    int size;
//    // 这里的head和tail都是虚拟的
//    DLinkedNode head;
//    DLinkedNode tail;
//    HashMap<Integer, DLinkedNode> map = new HashMap<>();    // 存放key、DLinedNode，方便查找链表元素
//
//    // 记得初始化
//    public LRUCache(int capacity) {
//        this.capacity = capacity;
//        this.size = 0;
//        head = new DLinkedNode();
//        tail = new DLinkedNode();
//        head.next = tail;
//        tail.prev = head;
//    }
//
//    public int get(int key) {
//        DLinkedNode node = map.get(key);
//        if (node == null) {
//            return -1;
//        }
//
//        moveToHead(node);    // 移动到头部，头部为最新访问的元素
//        return node.value;
//    }
//
//    public void put(int key, int value) {
//        DLinkedNode node = map.get(key);
//        if (node != null) {
//            node.value = value;
//            moveToHead(node);
//        } else {
//            DLinkedNode newNode = new DLinkedNode(key, value);
//            map.put(key, newNode);     // 注意添加到hash表
//            addToHead(newNode);        // 然后移动到头部
//            size++;
//
//            if (size > capacity) {
//                DLinkedNode oldTail = removeTail();   // 其实是找到tail的前一个节点并删除
//                map.remove(oldTail.key);       // 注意从hash表删除
//                size--;
//            }
//        }
//    }
//
//    // 删除当前节点然后添加到头部
//    private void moveToHead(DLinkedNode node) {
//        removeNode(node);
//        addToHead(node);
//    }
//
//    // 前、后
//    private void removeNode(DLinkedNode node) {
//        node.prev.next = node.next;
//        node.next.prev = node.prev;
//    }
//
//    // 左、右、后、前
//    private void addToHead(DLinkedNode node) {
//        node.prev = head;
//        node.next = head.next;
//        head.next.prev = node;
//        head.next = node;
//    }
//
//    // 前
//    private DLinkedNode removeTail() {
//        DLinkedNode oldTail = tail.prev;
//        removeNode(oldTail);
//        return oldTail;
//    }

    class DListNode {
        int key;
        int val;
        DListNode pre;
        DListNode next;

        public DListNode(int key, int val) {
            this.key = key;
            this.val = val;
        }

        public DListNode() {
        }
    }

    int capacity;
    int size;
    DListNode head;
    DListNode tail;
    HashMap<Integer, DListNode> map;


    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.size = 0;
        this.head = new DListNode();
        this.tail = new DListNode();
        head.next = tail;
        tail.pre = head;
        this.map = new HashMap<>();
    }

    public int get(int key) {
        DListNode node = map.get(key);
        if (node == null) {
            return -1;
        }
        moveToHead(node);
        return node.val;
    }

    public void put(int key, int value) {
        DListNode node = map.get(key);
        if (node != null) {
            node.val = value;
            moveToHead(node);
        } else {
            DListNode newNode = new DListNode(key, value);
            map.put(key, newNode);
            addToHead(newNode);
            size++;

            if (size > capacity) {
                DListNode tailPre = removeTail();
                map.remove(tailPre.key);
                size--;
            }
        }
    }

    private void moveToHead(DListNode node) {
        remove(node);
        addToHead(node);
    }

    private void remove(DListNode node) {
        node.pre.next = node.next;
        node.next.pre = node.pre;
    }

    private void addToHead(DListNode node) {
        node.pre = head;
        node.next = head.next;

        head.next = head.next.pre = node;
    }

    private DListNode removeTail() {
        DListNode tailPre = tail.pre;
        remove(tailPre);
        return tailPre;
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */
//leetcode submit region end(Prohibit modification and deletion)
