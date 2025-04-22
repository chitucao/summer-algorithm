package top.chitucao.summerframework.algorithm.binarysearchtree;

import top.chitucao.summerframework.algorithm.common.Node;

/**
 * BST 是一个二叉搜索树（Binary Search Tree, BST）的接口定义。
 * 二叉搜索树是一种有序的二叉树，满足以下性质：
 * - 左子树中所有节点的值均小于根节点的值；
 * - 右子树中所有节点的值均大于根节点的值；
 * - 左右子树也分别为二叉搜索树。
 *
 * @param <E> 树中存储的元素类型，必须实现 Comparable 接口以支持比较操作。
 * @author chitucao(zhonggang.zhu)
 * @version Id: BST.java, v 0.1 2025-04-22 16:42 chitucao Exp $$
 */
public interface BST<E extends Comparable<E>> {

    /**
     * 获取二叉搜索树中元素的数量。
     *
     * @return 树中元素的数量。
     */
    int size();

    /**
     * 判断二叉搜索树是否为空。
     *
     * @return 如果树为空，返回 true；否则返回 false。
     */
    boolean isEmpty();

    /**
     * 在二叉搜索树中查找指定值对应的节点。
     *
     * @param value 要查找的值。
     * @return 如果找到匹配的值，返回对应的节点；否则返回 null。
     */
    Node<E> find(E value);

    /**
     * 向二叉搜索树中添加一个新值。
     *
     * @param value 要添加的值。
     */
    void add(E value);

    /**
     * 判断二叉搜索树中是否包含指定值。
     *
     * @param value 要检查的值。
     * @return 如果树中包含该值，返回 true；否则返回 false。
     */
    boolean contains(E value);

    /**
     * 按照先序遍历（Pre-order Traversal）的方式遍历二叉搜索树。
     * 遍历顺序为：根节点 -> 左子树 -> 右子树。
     */
    void preOrder();

    /**
     * 按照中序遍历（In-order Traversal）的方式遍历二叉搜索树。
     * 遍历顺序为：左子树 -> 根节点 -> 右子树。
     * 对于二叉搜索树，中序遍历的结果是一个升序排列的序列。
     */
    void inOrder();

    /**
     * 按照后序遍历（Post-order Traversal）的方式遍历二叉搜索树。
     * 遍历顺序为：左子树 -> 右子树 -> 根节点。
     */
    void postOrder();

    /**
     * 按照层序遍历（Level-order Traversal）的方式遍历二叉搜索树。
     * 层序遍历从上到下、从左到右依次访问树中的节点。
     */
    void levelOrder();

    /**
     * 获取二叉搜索树中的最大值。
     *
     * @return 树中的最大值。如果树为空，返回 null。
     */
    E maximum();

    /**
     * 获取二叉搜索树中的最小值。
     *
     * @return 树中的最小值。如果树为空，返回 null。
     */
    E minimum();

    /**
     * 删除二叉搜索树中的最小值，并返回该值。
     *
     * @return 被删除的最小值。如果树为空，返回 null。
     */
    E removeMin();

    /**
     * 删除二叉搜索树中的最大值，并返回该值。
     *
     * @return 被删除的最大值。如果树为空，返回 null。
     */
    E removeMax();

    /**
     * 从二叉搜索树中删除指定值的节点。
     *
     * @param value 要删除的值。
     */
    void remove(E value);

    /**
     * 获取指定节点的父节点。
     *
     * @param node 要查询的节点。
     * @return 如果节点存在且不是根节点，返回其父节点；否则返回 null。
     */
    Node<E> parent(Node<E> node);

    /**
     * 获取指定节点的前驱节点（即值比该节点小的最大节点）。
     *
     * @param node 要查询的节点。
     * @return 如果前驱节点存在，返回该节点；否则返回 null。
     */
    Node<E> prev(Node<E> node);

    /**
     * 获取指定节点的后继节点（即值比该节点大的最小节点）。
     *
     * @param node 要查询的节点。
     * @return 如果后继节点存在，返回该节点；否则返回 null。
     */
    Node<E> next(Node<E> node);
}
