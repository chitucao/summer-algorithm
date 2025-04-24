//国际摩尔斯密码定义一种标准编码方式，将每个字母对应于一个由一系列点和短线组成的字符串， 比如: "a" 对应 ".-", "b" 对应 "-...", 
//"c" 对应 "-.-.", 等等。 
//
// 为了方便，所有26个英文字母对应摩尔斯密码表如下： 
//
// [".-","-...","-.-.","-..",".","..-.","--.","....","..",".---","-.-",".-..","-
//-","-.","---",".--.","--.-",".-.","...","-","..-","...-",".--","-..-","-.--","--
//.."] 
//
// 给定一个单词列表，每个单词可以写成每个字母对应摩尔斯密码的组合。例如，"cab" 可以写成 "-.-..--..."，(即 "-.-." + ".-" +
// "-..." 字符串的结合)。我们将这样一个连接过程称作单词翻译。 
//
// 返回我们可以获得所有词不同单词翻译的数量。 
//
// 例如:
//输入: words = ["gin", "zen", "gig", "msg"]
//输出: 2
//解释: 
//各单词翻译如下:
//"gin" -> "--...-."
//"zen" -> "--...-."
//"gig" -> "--...--."
//"msg" -> "--...--."
//
//共有 2 种不同翻译, "--...-." 和 "--...--.".
// 
//
// 
//
// 注意: 
//
// 
// 单词列表words 的长度不会超过 100。 
// 每个单词 words[i]的长度范围为 [1, 12]。 
// 每个单词 words[i]只包含小写字母。 
// 
// Related Topics 数组 哈希表 字符串 👍 164 👎 0

import top.dennyfly.datastructure.bobo.L13_Red_Black_Tree.RBTree;

//leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public class BST<E extends Comparable<E>> {

        private class Node {
            private E e;
            private Node left, right;

            public Node(E e) {
                this.e = e;
                this.left = null;
                this.right = null;
            }
        }

        private Node root;
        private int size;

        public BST() {
            this.root = null;
            size = 0;
        }

        public int size() {
            return size;
        }

        public boolean isEmpty() {
            return size == 0;
        }

        public void add(E e) {
            if (root == null) {
                root = new Node(e);
                size++;
            } else {
                add(root, e);
            }
        }

        private void add(Node node, E e) {
            if (e.equals(node.e)) {
                return;
            }

            if (e.compareTo(node.e) < 0 && node.left == null) {
                node.left = new Node(e);
                size++;
                return;
            } else if (e.compareTo(node.e) > 0 && node.right == null) {
                node.right = new Node(e);
                size++;
                return;
            }

            if (e.compareTo(node.e) < 0) {
                add(node.left, e);
            } else {
                add(node.right, e);
            }
        }
    }

    class RBTree<K extends Comparable<K>, V> {

        private static final boolean RED = true;
        private static final boolean BLACK = false;

        private class Node {

            public K key;
            public V value;
            public Node left, right;
            public boolean color;

            public Node(K key, V value) {
                this.key = key;
                this.value = value;
                this.left = null;
                this.right = null;
                // 初始化节点的时候默认为红色
                this.color = RED;
            }
        }

        private Node root;
        private int size;

        public RBTree() {
            // 初始化时为空节点
            root = null;
            size = 0;
        }

        public int getSize() {
            return this.size;
        }

        public boolean isEmpty() {
            return this.size == 0;
        }

        public V get(K key) {
            Node node = getNode(root, key);
            return node == null ? null : node.value;
        }

        public boolean contains(K key) {
            return getNode(root, key) != null;
        }

        public void set(K key, V newValue) {
            Node node = getNode(root, key);
            if (node == null) {
                throw new IllegalArgumentException(key + "doesn't exist!");
            }
            node.value = newValue;
        }

        public void add(K key, V value) {
            root = add(root, key, value);
            // 设置根节点为黑色
            root.color = BLACK;
        }

        private Node add(Node node, K key, V value) {
            if (node == null) {
                size++;
                return new Node(key, value);
            }

            if (key.compareTo(node.key) < 0) {
                node.left = add(node.left, key, value);
            } else if (key.compareTo(node.key) > 0) {
                node.right = add(node.right, key, value);
            } else {
                // 这是属于根据key更新value的情况
                node.value = value;
            }

            // 根绝条件节点后的逻辑链条，编写处理情况
            // 这3个判断条件不是if-else的关系，判断顺序也不能变
            // 由于是递归代码，假如返回的node是红色，则node返回给调用者后，还会执行上面的3个判断

            // 是否左旋
            if (isRed(node.right) && !isRed(node.left)) {
                node = leftRotate(node);
            }

            // 是否右旋
            if (isRed(node.left) && isRed(node.left.left)) {
                node = rightRotate(node);
            }

            // 是否翻转颜色
            if (isRed(node.left) && isRed(node.right)) {
                flipColors(node);
            }

            return node;
        }


        // 判断节点的颜色
        private boolean isRed(Node node) {
            if (node == null) {
                return BLACK;
            }
            return node.color;
        }

        private Node getNode(Node node, K key) {
            if (node == null) {
                return null;
            }
            if (key.equals(node.key)) {
                return node;
            } else if (key.compareTo(node.key) < 0) {
                return getNode(node.left, key);
            } else {
                return getNode(node.right, key);
            }
        }

        // 返回node为节点的二叉树的最小节点
        private Node minimum(Node node) {
            if (node.left == null) {
                return node;
            }
            return minimum(node.left);
        }

        // 删除node为节点的二叉树的最小节点，返回node节点
        private Node removeMin(Node node) {
            if (node.left == null) {
                Node rightNode = node.right;
                node.right = null;
                size--;
                return rightNode;
            }
            node.left = removeMin(node.left);
            return node;
        }

        public V remove(K key) {
            Node node = getNode(root, key);
            if (node != null) {
                root = remove(root, key);
                return node.value;
            }
            return null;
        }

        private Node remove(Node node, K key) {
            if (node == null) {
                return null;
            }

            if (key.compareTo(node.key) < 0) {
                node.left = remove(node.left, key);
                return node;
            } else if (key.compareTo(node.key) > 0) {
                node.right = remove(node.right, key);
                return node;
            } else {
                if (node.left == null) {
                    Node rightNode = node.right;
                    node.right = null;
                    size--;
                    return rightNode;
                } else if (node.right == null) {
                    Node leftNode = node.left;
                    node.left = null;
                    size--;
                    return leftNode;
                } else {
                    Node minRight = minimum(node.right);
                    minRight.right = removeMin(node.right);
                    minRight.left = node.left;
                    node.left = node.right = null;
                    return minRight;
                }
            }
        }


        //   node                     x
        //  /   \     左旋转         /  \
        // T1   x   --------->   node   T3
        //     / \              /   \
        //    T2 T3            T1   T2
        private Node leftRotate(Node node) {
            Node x = node.right;

            node.right = x.left;
            x.left = node;

            x.color = node.color;
            node.color = RED;

            return x;
        }

        //     node                   x
        //    /   \     右旋转       /  \
        //   x    T2   ------->   y   node
        //  / \                       /  \
        // y  T1                     T1  T2
        private Node rightRotate(Node node) {
            Node x = node.left;

            node.left = x.right;
            x.right = node;

            x.color = node.color;
            node.color = RED;

            return x;
        }

        // 颜色翻转
        private void flipColors(Node node) {
            node.color = RED;
            node.left.color = BLACK;
            node.right.color = BLACK;
        }


    }

    public int uniqueMorseRepresentations(String[] words) {
        return solution2(words);
    }

    // 二叉树
    private int solution1(String[] words) {
        BST<String> bst = new BST<String>();
        String[] arr = {".-", "-...", "-.-.", "-..", ".", "..-.", "--.", "....", "..", ".---", "-.-", ".-..", "--", "-.", "---", ".--.", "--.-", ".-.", "...", "-", "..-", "...-", ".--", "-..-", "-.--", "--.."};
        for (String word : words) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < word.length(); i++) {
                sb.append(arr[word.charAt(i) - 'a']);
            }
            bst.add(sb.toString());
        }
        return bst.size();
    }

    private int solution2(String[] words) {
        RBTree<String, Object> rbTree = new RBTree<String, Object>();
        String[] arr = {".-", "-...", "-.-.", "-..", ".", "..-.", "--.", "....", "..", ".---", "-.-", ".-..", "--", "-.", "---", ".--.", "--.-", ".-.", "...", "-", "..-", "...-", ".--", "-..-", "-.--", "--.."};
        for (String word : words) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < word.length(); i++) {
                sb.append(arr[word.charAt(i) - 'a']);
            }
            rbTree.add(sb.toString(),null);
        }
        return rbTree.getSize();

    }
}
//leetcode submit region end(Prohibit modification and deletion)
