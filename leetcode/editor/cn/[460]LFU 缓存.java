//请你为 最不经常使用（LFU）缓存算法设计并实现数据结构。 
//
// 实现 LFUCache 类： 
//
// 
// LFUCache(int capacity) - 用数据结构的容量 capacity 初始化对象 
// int get(int key) - 如果键 key 存在于缓存中，则获取键的值，否则返回 -1 。 
// void put(int key, int value) - 如果键 key 已存在，则变更其值；如果键不存在，请插入键值对。当缓存达到其容量 
//capacity 时，则应该在插入新项之前，移除最不经常使用的项。在此问题中，当存在平局（即两个或更多个键具有相同使用频率）时，应该去除 最近最久未使用 的键。 
// 
//
// 为了确定最不常使用的键，可以为缓存中的每个键维护一个 使用计数器 。使用计数最小的键是最久未使用的键。 
//
// 当一个键首次插入到缓存中时，它的使用计数器被设置为 1 (由于 put 操作)。对缓存中的键执行 get 或 put 操作，使用计数器的值将会递增。 
//
// 函数 get 和 put 必须以 O(1) 的平均时间复杂度运行。 
//
// 
//
// 示例： 
//
// 
//输入：
//["LFUCache", "put", "put", "get", "put", "get", "get", "put", "get", "get", 
//"get"]
//[[2], [1, 1], [2, 2], [1], [3, 3], [2], [3], [4, 4], [1], [3], [4]]
//输出：
//[null, null, null, 1, null, -1, 3, null, -1, 3, 4]
//
//解释：
//// cnt(x) = 键 x 的使用计数
//// cache=[] 将显示最后一次使用的顺序（最左边的元素是最近的）
//LFUCache lfu = new LFUCache(2);
//lfu.put(1, 1);   // cache=[1,_], cnt(1)=1
//lfu.put(2, 2);   // cache=[2,1], cnt(2)=1, cnt(1)=1
//lfu.get(1);      // 返回 1
//                 // cache=[1,2], cnt(2)=1, cnt(1)=2
//lfu.put(3, 3);   // 去除键 2 ，因为 cnt(2)=1 ，使用计数最小
//                 // cache=[3,1], cnt(3)=1, cnt(1)=2
//lfu.get(2);      // 返回 -1（未找到）
//lfu.get(3);      // 返回 3
//                 // cache=[3,1], cnt(3)=2, cnt(1)=2
//lfu.put(4, 4);   // 去除键 1 ，1 和 3 的 cnt 相同，但 1 最久未使用
//                 // cache=[4,3], cnt(4)=1, cnt(3)=2
//lfu.get(1);      // 返回 -1（未找到）
//lfu.get(3);      // 返回 3
//                 // cache=[3,4], cnt(4)=1, cnt(3)=3
//lfu.get(4);      // 返回 4
//                 // cache=[3,4], cnt(4)=2, cnt(3)=3 
//
// 
//
// 提示： 
//
// 
// 0 <= capacity <= 10⁴ 
// 0 <= key <= 10⁵ 
// 0 <= value <= 10⁹ 
// 最多调用 2 * 10⁵ 次 get 和 put 方法 
// 
// Related Topics 设计 哈希表 链表 双向链表 👍 512 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;

/**
 * 解法1：哈希表+平衡二叉树
 * 解法2：双哈希表
 */
class LFUCache {

//    public LFUCache(int capacity) {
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
//     * 哈希表+平衡二叉树
//     * 时间复杂度 O(log(n))
//     * 空间复杂度 O(n) n即是capacity的大小
//     */
//    // 这个类只关心cnt和time，优先按照cnt从小到大，然后是time从小到大
//    class Node implements Comparable<Node> {
//        int key;
//        int value;
//        int cnt;
//        int time;
//
//        public Node(int key, int value, int cnt, int time) {
//            this.key = key;
//            this.value = value;
//            this.cnt = cnt;
//            this.time = time;
//        }
//
//        // 优先cnt，然后time
//        @Override
//        public int compareTo(Node o) {
//            return this.cnt == o.cnt ? this.time - o.time : this.cnt - o.cnt;
//        }
//
//        @Override
//        public boolean equals(Object obj) {
//            if (this == obj) {
//                return true;
//            }
//            if (obj instanceof Node) {
//                Node o = (Node) obj;
//                return this.cnt == o.cnt && this.time == o.time;
//            }
//
//            return false;
//        }
//
//        @Override
//        public int hashCode() {
//            return cnt * 1000000007 + time; // cnt的优先级远高于time的优先级
//        }
//
//    }
//
//    int capacity;
//    int time;   // 表示当前时间，每次get或者put都会+1
//    Map<Integer, Node> map;
//    TreeSet<Node> treeSet;
//
//
//    public LFUCache(int capacity) {
//        this.capacity = capacity;
//        this.time = 0;
//        map = new HashMap<>();
//        treeSet = new TreeSet<>();
//    }
//
//    public int get(int key) {
//        Node node = map.get(key);
//        if (node == null) {
//            return -1;
//        }
//
//        treeSet.remove(node);   // 删除旧的
//
//        // 更新访问频次和时间后加入新的
//        node.cnt += 1;
//        node.time = ++time;
//        treeSet.add(node);
//
//        map.put(key, node);  // 重新加入哈希映射
//        return node.value;
//    }
//
//    public void put(int key, int value) {
//        // 如果不单独维护size变量，注意这里的判断
//        if (capacity == 0) {
//            return;
//        }
//
//        Node node = map.get(key);
//        if (node != null) {
//            treeSet.remove(node);
//
//            node.value = value;
//            node.cnt += 1;
//            node.time = ++time;
//            treeSet.add(node);
//
//            map.put(key, node);
//        } else {
//            // 注意这里要放到前面，放入后面删除的可能是刚加入的元素（刚加入的元素频次只有1）
//            if (map.size() == capacity) { // 从哈希表和平衡二叉树中删除最近最少使用的缓存
//                map.remove(treeSet.first().key);
//                treeSet.remove(treeSet.first());
//            }
//
//            Node newNode = new Node(key, value, 1, ++time);
//            treeSet.add(newNode);
//            map.put(key, newNode);
//        }
//    }

    /**
     * 双哈希表
     * 时间复杂度 O(1)
     * 空间复杂度 O(n) n即是capacity的大小
     * #思路
     * 1.定义一个链表节点，包含key,value,freq；
     * 2.定义一个双向链表，包含虚拟头节点尾节点，这里双向链表的插入和删除是O(1)的；
     * 4.定义两个基础变量capacity和minFreq（用于缓存满时的删除操作）；
     * 5.定义两个哈希映射，其中一个存放key和Node节点，有了该node节点，就可以方便的后续操作双向链表插入删除；
     * 6.另外一个存放freq和双向链表，在已知freq和node的情况下，可以方便的对该层进行插入删除；
     */
    class Node {
        int key;
        int value;
        int freq;

        Node prev;
        Node next;

        Node() {
            this(-1, -1, 0);
        }

        Node(int key, int value, int freq) {
            this.key = key;
            this.value = value;
            this.freq = freq;
        }
    }

    class DLinkedList {
        // 这里的head和tail都是虚拟的
        Node head;
        Node tail;
        int size;

        public DLinkedList() {
            head = new Node();
            tail = new Node();
            head.next = tail;
            tail.prev = head;
            size = 0;
        }

        public void addToHead(Node node) {
            node.prev = head;
            node.next = head.next;
            head.next.prev = node;
            head.next = node;
            size++;
        }

        public void remove(Node node) {
            node.prev.next = node.next;
            node.next.prev = node.prev;
            size--;
        }

        public Node getHead() {
            return head.next;
        }

        public Node getTail() {
            return tail.prev;
        }

    }

    int minFreq;
    int capacity;
    Map<Integer, Node> keyTable;
    Map<Integer, DLinkedList> freqTable;

    public LFUCache(int capacity) {
        this.minFreq = 0;
        this.capacity = capacity;
        keyTable = new HashMap<>();
        freqTable = new HashMap<>();
    }

    public int get(int key) {
        if (capacity == 0 || !keyTable.containsKey(key)) {
            return -1;
        }

        Node node = keyTable.get(key);
        int value = node.value;
        int freq = node.freq;

        // 删除后重新加入
        freqTable.get(freq).remove(node);

        // 判断该freq的是否为空，为空时需要删除和判断增加minFreq
        if (freqTable.get(freq).size == 0) {
            freqTable.remove(freq);
            if (minFreq == freq) {
                minFreq++;
            }
        }

        // 放到freq+1的第一个位置，同时更新两个哈希映射对应的key
        DLinkedList list = freqTable.getOrDefault(freq + 1, new DLinkedList());
        list.addToHead(new Node(key, value, freq + 1));
        freqTable.put(freq + 1, list);
        keyTable.put(key, freqTable.get(freq + 1).getHead());

        return value;
    }

    public void put(int key, int value) {
        if (capacity == 0) {
            return;
        }

        // 如果不包含，则加入新节点
        if (!keyTable.containsKey(key)) {
            // 缓存满时的删除操作
            if (keyTable.size() == capacity) {
                Node node = freqTable.get(minFreq).getTail();

                keyTable.remove(node.key);
                freqTable.get(minFreq).remove(node);

                // 判断是否需要删除最小的freq
                // 这里不需要维护minFreq，因为是新增节点下面会在加入节点后维护minFreq = 1
                if (freqTable.get(minFreq).size == 0) {
                    freqTable.remove(minFreq);
                }
            }

            // 新加入的放到freq = 1的位置
            DLinkedList list = freqTable.getOrDefault(1, new DLinkedList());
            list.addToHead(new Node(key, value, 1));
            freqTable.put(1, list);
            keyTable.put(key, freqTable.get(1).getHead());

            // 注意更新minFreq
            minFreq = 1;
        } else {
            // 与get操作一致，多了一个更新缓存值的操作
            Node node = keyTable.get(key);
            int freq = node.freq;

            // 其实每次都是先删除后添加的操作
            freqTable.get(freq).remove(node);

            if (freqTable.get(freq).size == 0) {
                freqTable.remove(freq);
                if (minFreq == freq) {
                    minFreq++;
                }
            }

            DLinkedList list = freqTable.getOrDefault(freq + 1, new DLinkedList());
            list.addToHead(new Node(key, value, freq + 1));
            freqTable.put(freq + 1, list);
            keyTable.put(key, freqTable.get(freq + 1).getHead());
        }
    }
}

/**
 * Your LFUCache object will be instantiated and called as such:
 * LFUCache obj = new LFUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */
//leetcode submit region end(Prohibit modification and deletion)
