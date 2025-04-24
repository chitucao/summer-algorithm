//Trie（发音类似 "try"）或者说 前缀树 是一种树形数据结构，用于高效地存储和检索字符串数据集中的键。这一数据结构有相当多的应用情景，例如自动补完和拼
//写检查。 
//
// 请你实现 Trie 类： 
//
// 
// Trie() 初始化前缀树对象。 
// void insert(String word) 向前缀树中插入字符串 word 。 
// boolean search(String word) 如果字符串 word 在前缀树中，返回 true（即，在检索之前已经插入）；否则，返回 
//false 。 
// boolean startsWith(String prefix) 如果之前已经插入的字符串 word 的前缀之一为 prefix ，返回 true ；否
//则，返回 false 。 
// 
//
// 
//
// 示例： 
//
// 
//输入
//["Trie", "insert", "search", "search", "startsWith", "insert", "search"]
//[[], ["apple"], ["apple"], ["app"], ["app"], ["app"], ["app"]]
//输出
//[null, null, true, false, true, null, true]
//
//解释
//Trie trie = new Trie();
//trie.insert("apple");
//trie.search("apple");   // 返回 True
//trie.search("app");     // 返回 False
//trie.startsWith("app"); // 返回 True
//trie.insert("app");
//trie.search("app");     // 返回 True
// 
//
// 
//
// 提示： 
//
// 
// 1 <= word.length, prefix.length <= 2000 
// word 和 prefix 仅由小写英文字母组成 
// insert、search 和 startsWith 调用次数 总计 不超过 3 * 10⁴ 次 
// 
// Related Topics 设计 字典树 哈希表 字符串 👍 915 👎 0


import java.util.TreeMap;

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：基于数组实现
 * 解法2：基于HashMap实现
 * 解法3：基于TreeMap实现
 */
class Trie {

//    public Trie() {
//
//    }
//
//    public void insert(String word) {
//
//    }
//
//    public boolean search(String word) {
//
//    }
//
//    public boolean startsWith(String prefix) {
//
//    }

//    /**
//     * 基于数组实现
//     * 时间复杂度 构造方法：O(1) insert：O(len) search：O(len) startsWith：O(len)
//     * 空间复杂度 字符集的长度
//     */
//    class Node {
//        boolean isEnd;
//        Node[] next;
//
//        public Node() {
//            this.isEnd = false;
//            this.next = new Node[26];
//        }
//    }
//
//    Node root;
//    int size;
//
//    public Trie() {
//        this.root = new Node();
//        this.size = 0;
//    }
//
//
//    public void insert(String word) {
//        int n = word.length();
//        Node cur = root;
//        for (int i = 0; i < n; i++) {
//            char c = word.charAt(i);
//            Node node = cur.next[c - 'a'];
//            if (node == null) {
//                cur.next[c - 'a'] = new Node();
//            }
//            cur = cur.next[c - 'a'];
//        }
//        if (!cur.isEnd) {
//            cur.isEnd = true;
//        }
//    }
//
//    public boolean search(String word) {
//        int n = word.length();
//        Node cur = root;
//        for (int i = 0; i < n; i++) {
//            char c = word.charAt(i);
//            Node node = cur.next[c - 'a'];
//            if (node == null) {
//                return false;
//            }
//            cur = cur.next[c - 'a'];
//        }
//        return cur.isEnd;
//    }
//
//    public boolean startsWith(String prefix) {
//        int n = prefix.length();
//        Node cur = root;
//        for (int i = 0; i < n; i++) {
//            char c = prefix.charAt(i);
//            Node node = cur.next[c - 'a'];
//            if (node == null) {
//                return false;
//            }
//            cur = cur.next[c - 'a'];
//        }
//        return true;
//    }

    class Node {
        boolean isEnd;
        Node[] next;

        public Node() {
            this.isEnd = false;
            this.next = new Node[26];
        }
    }

    Node root;

    public Trie() {
        this.root = new Node();
    }

    public void insert(String word) {
        int n = word.length();
        Node cur = root;
        for (int i = 0; i < n; i++) {
            char c = word.charAt(i);
            Node node = cur.next[c - 'a'];
            if (node == null) {
                cur.next[c - 'a'] = new Node();
            }
            cur = cur.next[c - 'a'];
        }
        if (!cur.isEnd) {
            cur.isEnd = true;
        }
    }

    public boolean search(String word) {
        int n = word.length();
        Node cur = root;
        for (int i = 0; i < n; i++) {
            char c = word.charAt(i);
            Node node = cur.next[c - 'a'];
            if (node == null) {
                return false;
            }
            cur = cur.next[c - 'a'];
        }
        return cur.isEnd;
    }

    public boolean startsWith(String prefix) {
        int n = prefix.length();
        Node cur = root;
        for (int i = 0; i < n; i++) {
            char c = prefix.charAt(i);
            Node node = cur.next[c - 'a'];
            if (node == null) {
                return false;
            }
            cur = cur.next[c - 'a'];
        }
        return true;
    }
}

/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */
//leetcode submit region end(Prohibit modification and deletion)
