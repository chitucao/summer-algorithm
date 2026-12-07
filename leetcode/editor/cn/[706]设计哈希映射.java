//不使用任何内建的哈希表库设计一个哈希映射（HashMap）。 
//
// 实现 MyHashMap 类： 
//
// 
// MyHashMap() 用空映射初始化对象 
// void put(int key, int value) 向 HashMap 插入一个键值对 (key, value) 。如果 key 已经存在于映射中，
//则更新其对应的值 value 。 
// int get(int key) 返回特定的 key 所映射的 value ；如果映射中不包含 key 的映射，返回 -1 。 
// void remove(key) 如果映射中存在 key 的映射，则移除 key 和它所对应的 value 。 
// 
//
// 
//
// 示例： 
//
// 
//输入：
//["MyHashMap", "put", "put", "get", "get", "put", "get", "remove", "get"]
//[[], [1, 1], [2, 2], [1], [3], [2, 1], [2], [2], [2]]
//输出：
//[null, null, null, 1, -1, null, 1, null, -1]
//
//解释：
//MyHashMap myHashMap = new MyHashMap();
//myHashMap.put(1, 1); // myHashMap 现在为 [[1,1]]
//myHashMap.put(2, 2); // myHashMap 现在为 [[1,1], [2,2]]
//myHashMap.get(1);    // 返回 1 ，myHashMap 现在为 [[1,1], [2,2]]
//myHashMap.get(3);    // 返回 -1（未找到），myHashMap 现在为 [[1,1], [2,2]]
//myHashMap.put(2, 1); // myHashMap 现在为 [[1,1], [2,1]]（更新已有的值）
//myHashMap.get(2);    // 返回 1 ，myHashMap 现在为 [[1,1], [2,1]]
//myHashMap.remove(2); // 删除键为 2 的数据，myHashMap 现在为 [[1,1]]
//myHashMap.get(2);    // 返回 -1（未找到），myHashMap 现在为 [[1,1]]
// 
//
// 
//
// 提示： 
//
// 
// 0 <= key, value <= 10⁶ 
// 最多调用 10⁴ 次 put、get 和 remove 方法 
// 
//
// Related Topics 设计 数组 哈希表 链表 哈希函数 👍 469 👎 0

//leetcode submit region begin(Prohibit modification and deletion)
class MyHashMap {

    //    public MyHashMap() {
    //        
    //    }
    //    
    //    public void put(int key, int value) {
    //        
    //    }
    //    
    //    public int get(int key) {
    //        
    //    }
    //    
    //    public void remove(int key) {
    //        
    //    }

    static class Node {
        int  key;
        int  value;
        Node next;

        Node(int key, int value, Node next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    // 取质数，分散更均匀
    private static final int SIZE   = 769;

    Node[]                   bucket = new Node[SIZE];

    public MyHashMap() {

    }

    // 这里有两种场景，先判断更新，后头插
    public void put(int key, int value) {
        int h = hash(key);
        for (Node cur = bucket[h]; cur != null; cur = cur.next) {
            if (cur.key == key) {
                cur.value = value;
                return;
            }
        }
        // 注意是头插，不要遗漏后面的节点
        bucket[h] = new Node(key, value, bucket[h]);
    }

    public int get(int key) {
        int h = hash(key);
        for (Node cur = bucket[h]; cur != null; cur = cur.next) {
            if (cur.key == key) {
                return cur.value;
            }
        }
        return -1;
    }

    // 用虚拟头节点处理链表的删除
    public void remove(int key) {
        int h = hash(key);
        Node dummy = new Node(-1, -1, bucket[h]);
        for (Node prev = dummy; prev.next != null; prev = prev.next) {
            if (prev.next.key == key) {
                prev.next = prev.next.next;
                break; // 记得break
            }
        }
        // 头节点被删掉时，把桶指向新的头节点
        bucket[h] = dummy.next;
    }

    private int hash(int key) {
        return key % SIZE;
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */
//leetcode submit region end(Prohibit modification and deletion)
