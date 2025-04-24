//请你设计一个数据结构，支持 添加新单词 和 查找字符串是否与任何先前添加的字符串匹配 。 
//
// 实现词典类 WordDictionary ： 
//
// 
// WordDictionary() 初始化词典对象 
// void addWord(word) 将 word 添加到数据结构中，之后可以对它进行匹配 
// bool search(word) 如果数据结构中存在字符串与 word 匹配，则返回 true ；否则，返回 false 。word 中可能包含一些 
//'.' ，每个 . 都可以表示任何一个字母。 
// 
//
// 
//
// 示例： 
//
// 
//输入：
//["WordDictionary","addWord","addWord","addWord","search","search","search",
//"search"]
//[[],["bad"],["dad"],["mad"],["pad"],["bad"],[".ad"],["b.."]]
//输出：
//[null,null,null,null,false,true,true,true]
//
//解释：
//WordDictionary wordDictionary = new WordDictionary();
//wordDictionary.addWord("bad");
//wordDictionary.addWord("dad");
//wordDictionary.addWord("mad");
//wordDictionary.search("pad"); // return False
//wordDictionary.search("bad"); // return True
//wordDictionary.search(".ad"); // return True
//wordDictionary.search("b.."); // return True
// 
//
// 
//
// 提示： 
//
// 
// 1 <= word.length <= 500 
// addWord 中的 word 由小写英文字母组成 
// search 中的 word 由 '.' 或小写英文字母组成 
// 最多调用 50000 次 addWord 和 search 
// 
// Related Topics 深度优先搜索 设计 字典树 字符串 👍 285 👎 0


import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：基于HashMap实现
 */
class WordDictionary {

//    public WordDictionary() {
//
//    }
//
//    public void addWord(String word) {
//
//    }
//
//    public boolean search(String word) {
//
//    }

//    class Node {
//        private boolean isWord;
//        private TreeMap<Character, Node> next;
//
//        public Node(boolean isWord) {
//            this.isWord = isWord;
//            this.next = new TreeMap<>();
//        }
//
//        public Node() {
//            this(false);
//        }
//    }
//
//    private Node root;
//
//    public WordDictionary() {
//        this.root = new Node();
//    }
//
//    public void addWord(String word) {
//        Node cur = root;
//        for (int i = 0; i < word.length(); i++) {
//            Character c = word.charAt(i);
//            if (cur.next.get(c) == null) {
//                cur.next.put(c, new Node());
//            }
//            cur = cur.next.get(c);
//        }
//
//        if (!cur.isWord) {
//            cur.isWord = true;
//        }
//    }
//
//    public boolean search(String word) {
//        return match(root, word, 0);
//    }
//
//    private boolean match(Node node, String word, int index) {
//        if (index == word.length()) {
//            return node.isWord;
//        }
//
//        Character c = word.charAt(index);
//
//        if (c != '.') {
//            if (node.next.get(c) == null) {
//                return false;
//            }
//            return match(node.next.get(c), word, index + 1);
//        } else {
//            // 遍历完所有的下一个节点，判断下一个节点的下一个节点是否匹配
//            for (Character nextChar : node.next.keySet()) {
//                if (match(node.next.get(nextChar), word, index + 1)) {
//                    return true;
//                }
//            }
//            return false;
//        }
//    }

    /**
     * 基于HashMap实现的前缀树
     * #思路
     * 定义一个递归函数，search中遇到.需要遍历所有后续节点，判断index+1和这些节点是否匹配
     */
    class Node {
        boolean isEnd;
        HashMap<Character, Node> next;

        public Node() {
            this.isEnd = false;
            this.next = new HashMap<>();
        }
    }

    Node root;

    public WordDictionary() {
        this.root = new Node();
    }


    public void addWord(String word) {
        int n = word.length();
        Node cur = root;
        for (int i = 0; i < n; i++) {
            char c = word.charAt(i);
            Node node = cur.next.get(c);
            if (node == null) {
                cur.next.put(c, new Node());
            }
            cur = cur.next.get(c);
        }
        if (!cur.isEnd) {
            cur.isEnd = true;
        }
    }

    public boolean search(String word) {
        return match(root, word, 0);
    }

    private boolean match(Node node, String word, int index) {
        if (index == word.length()) {
            return node.isEnd;
        }

        char c = word.charAt(index);
        if (c != '.') {
            if (node.next.get(c) == null) {
                return false;
            }
            return match(node.next.get(c), word, index + 1);
        } else {
            for (Node next : node.next.values()) {
                if (match(next, word, index + 1)) {
                    return true;
                }
            }
            return false;
        }
    }
}

/**
 * Your WordDictionary object will be instantiated and called as such:
 * WordDictionary obj = new WordDictionary();
 * obj.addWord(word);
 * boolean param_2 = obj.search(word);
 */
//leetcode submit region end(Prohibit modification and deletion)
