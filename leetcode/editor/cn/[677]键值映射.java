//设计一个 map ，满足以下几点: 
//
// 
// 字符串表示键，整数表示值 
// 返回具有前缀等于给定字符串的键的值的总和 
// 
//
// 实现一个 MapSum 类： 
//
// 
// MapSum() 初始化 MapSum 对象 
// void insert(String key, int val) 插入 key-val 键值对，字符串表示键 key ，整数表示值 val 。如果键 
//key 已经存在，那么原来的键值对 key-value 将被替代成新的键值对。 
// int sum(string prefix) 返回所有以该前缀 prefix 开头的键 key 的值的总和。 
// 
//
// 
//
// 示例 1： 
//
// 
//输入：
//["MapSum", "insert", "sum", "insert", "sum"]
//[[], ["apple", 3], ["ap"], ["app", 2], ["ap"]]
//输出：
//[null, null, 3, null, 5]
//
//解释：
//MapSum mapSum = new MapSum();
//mapSum.insert("apple", 3);  
//mapSum.sum("ap");           // 返回 3 (apple = 3)
//mapSum.insert("app", 2);    
//mapSum.sum("ap");           // 返回 5 (apple + app = 3 + 2 = 5)
// 
//
// 
//
// 提示： 
//
// 
// 1 <= key.length, prefix.length <= 50 
// key 和 prefix 仅由小写英文字母组成 
// 1 <= val <= 1000 
// 最多调用 50 次 insert 和 sum 
// 
//
// Related Topics 设计 字典树 哈希表 字符串 👍 217 👎 0


import java.util.HashMap;
import java.util.Map;

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：暴力扫描
 * 解法2：哈希映射前缀
 * 解法3：前缀树+哈希映射
 */
class MapSum {

//    public MapSum() {
//
//    }
//    
//    public void insert(String key, int val) {
//
//    }
//    
//    public int sum(String prefix) {
//
//    }

    /**
     * 暴力扫描
     * 时间复杂度 insert：O(1) sum：O(MN) M表示单词最大长度 N表示单词数量
     * 空间复杂度 O(MN) M表示前缀长度 N表示单词数量
     * <p>
     * #思路
     * 遍历hashmap中的key判断是否包含某个前缀，如果包含，纳入和的统计
     */
//    HashMap<String, Integer> map;
//
//    public MapSum() {
//        map = new HashMap<>();
//    }
//
//    public void insert(String key, int val) {
//        map.put(key, val);
//    }
//
//    public int sum(String prefix) {
//        int sum = 0;
//        for (Map.Entry<String, Integer> entry : map.entrySet()) {
//            if (entry.getKey().startsWith(prefix)) {
//                sum += entry.getValue();
//            }
//        }
//        return sum;
//    }

    /**
     * 哈希映射前缀
     * 时间复杂度 insert：O(n^2) sum：O(1)
     * 空间复杂度 O(MN)  M表示单词的长度 N表示单词的数量
     * <p>
     * #思路
     * 针对组成key的所有字母，都在prefixMap中存储一下
     */
//    HashMap<String, Integer> map;
//    HashMap<String, Integer> prefixMap;
//
//    public MapSum() {
//        map = new HashMap<>();
//        prefixMap = new HashMap<>();
//    }
//
//    public void insert(String key, int val) {
//        int delta = val - map.getOrDefault(key, 0);
//        map.put(key, val);
//
//        int n = key.length();
//        for (int i = 1; i <= n; i++) {
//            String prefix = key.substring(0, i);
//            prefixMap.put(prefix, prefixMap.getOrDefault(prefix, 0) + delta);
//        }
//    }
//
//    public int sum(String prefix) {
//        return prefixMap.getOrDefault(prefix, 0);
//    }

    /**
     * 前缀树+哈希映射
     * 时间复杂度 insert：O(M) sum：O(M)  M表示前缀长度
     * 空间复杂度 CNM    C表示长度，前缀树和哈希映射存了两份，N表示单词的数量，M表示单词的最大长度
     * <p>
     * #思路
     * 使用前缀树记录每个key对应的val，使用hashmap来记录相同key时的增量
     */
    class Node {
        int val;
        HashMap<Character, Node> next;

        public Node(int val) {
            this.val = val;
            this.next = new HashMap<>();
        }
    }

    Node root;
    HashMap<String, Integer> map;

    public MapSum() {
        this.root = new Node(0);
        this.map = new HashMap<>();
    }

    public void insert(String key, int val) {
        // 这里通过map来计算增量
        int delta = val - map.getOrDefault(key, 0);
        map.put(key, val);

        int n = key.length();
        Node cur = root;
        for (int i = 0; i < n; i++) {
            char c = key.charAt(i);
            Node node = cur.next.get(c);
            if (node == null) {
                cur.next.put(c, new Node(delta));
            } else {
                node.val += delta;
            }
            cur = cur.next.get(c);
        }
    }

    public int sum(String prefix) {
        int n = prefix.length();
        Node cur = root;
        for (int i = 0; i < n; i++) {
            char c = prefix.charAt(i);
            Node node = cur.next.get(c);
            if (node == null) {
                return 0;
            }
            cur = cur.next.get(c);
        }
        return cur.val;
    }

}

/**
 * Your MapSum object will be instantiated and called as such:
 * MapSum obj = new MapSum();
 * obj.insert(key,val);
 * int param_2 = obj.sum(prefix);
 */
//leetcode submit region end(Prohibit modification and deletion)
