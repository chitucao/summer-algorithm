package top.chitucao.summerframework.algorithm.avltree;

/**
 * AVLTree 是一个定义 AVL 树操作的接口。
 * AVL 树是一种自平衡二叉搜索树，能够保证插入、删除和查找操作的时间复杂度为 O(log n)。
 * 
 * @param <K> 键的类型，必须实现 Comparable 接口以支持比较操作。
 * @param <V> 值的类型。
 * 
 * @author chitucao(zhonggang.zhu)
 * @version Id: AVLTree.java, v 0.1 2025-04-23 15:24 chitucao Exp $$
 */
public interface AVLTree<K extends Comparable<K>, V> {

    /**
     * 获取 AVL 树中元素的数量。
     * 
     * @return 返回 AVL 树的大小。
     */
    int getSize();

    /**
     * 判断 AVL 树是否为空。
     * 
     * @return 如果 AVL 树为空，则返回 true；否则返回 false。
     */
    boolean isEmpty();

    /**
     * 向 AVL 树中添加一个键值对。
     * 
     * @param key 键，用于定位存储位置。
     * @param val 值，与键关联的数据。
     */
    void add(K key, V val);

    /**
     * 获取指定键对应的值。
     * 
     * @param key 要查询的键。
     * @return 返回与键对应的值；如果键不存在，则返回 null。
     */
    V get(K key);

    /**
     * 更新指定键对应的值。
     * 
     * @param key 键，用于定位存储位置。
     * @param val 新的值，用于替换旧值。
     */
    void set(K key, V val);

    /**
     * 从 AVL 树中移除指定键及其对应的值。
     * 
     * @param key 要移除的键。
     * @return 返回被移除的值；如果键不存在，则返回 null。
     */
    V remove(K key);

    /**
     * 判断 AVL 树中是否包含指定的键。
     * 
     * @param key 要检查的键。
     * @return 如果 AVL 树中包含该键，则返回 true；否则返回 false。
     */
    boolean contains(K key);

    /**
     * 检查 AVL 树是否满足二叉搜索树的性质。
     * 
     * @return 如果 AVL 树是有效的二叉搜索树，则返回 true；否则返回 false。
     */
    boolean isBST();

    /**
     * 检查 AVL 树是否平衡。
     * 
     * @return 如果 AVL 树是平衡的，则返回 true；否则返回 false。
     */
    boolean isBalanced();

    /**
     * Node 是 AVL 树的节点类，表示 AVL 树中的每个节点。
     * 
     * @param <K> 键的类型，必须实现 Comparable 接口以支持比较操作。
     * @param <V> 值的类型。
     */
    class Node<K extends Comparable<K>, V> {
        /**
         * 节点的键。
         */
        public K          key;

        /**
         * 节点的值。
         */
        public V          val;

        /**
         * 左子节点。
         */
        public Node<K, V> left;

        /**
         * 右子节点。
         */
        public Node<K, V> right;

        /**
         * 节点的高度。
         */
        public int        height;

        /**
         * 构造函数，初始化节点的键和值。
         * 
         * @param key 键。
         * @param val 值。
         */
        public Node(K key, V val) {
            this.key = key;
            this.val = val;
            this.left = this.right = null;
            this.height = 1;
        }
    }
}
