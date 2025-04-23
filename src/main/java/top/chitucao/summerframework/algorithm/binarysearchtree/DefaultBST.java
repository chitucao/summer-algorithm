package top.chitucao.summerframework.algorithm.binarysearchtree;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

import top.chitucao.summerframework.algorithm.common.Node;

/**
 * DefaultBST 是一个二叉搜索树（Binary Search Tree, BST）的具体实现类。
 * 该类支持对二叉搜索树的基本操作，包括添加、删除、查找、遍历等。
 *
 * @param <E> 树中存储的元素类型，必须实现 Comparable 接口以支持比较操作。
 * @author chitucao(zhonggang.zhu)
 * @version Id: DefaultBST.java, v 0.1 2025-04-22 16:48 chitucao Exp $$
 */
public class DefaultBST<E extends Comparable<E>> implements BST<E> {

    private Node<E> root; // 二叉搜索树的根节点。
    private int     size; // 树中元素的数量。

    /**
     * 构造一个新的空二叉搜索树实例。
     */
    public DefaultBST() {
        this.root = null;
        size = 0;
    }

    /**
     * 获取二叉搜索树中元素的数量。
     *
     * @return 树中元素的数量。
     */
    @Override
    public int size() {
        return size;
    }

    /**
     * 判断二叉搜索树是否为空。
     *
     * @return 如果树为空，返回 true；否则返回 false。
     */
    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * 在二叉搜索树中查找指定值对应的节点。
     *
     * @param e 要查找的值。
     * @return 如果找到匹配的值，返回对应的节点；否则返回 null。
     */
    @Override
    public Node<E> find(E e) {
        return find(root, e);
    }

    /**
     * 递归查找指定值对应的节点。
     *
     * @param node  当前子树的根节点。
     * @param value 要查找的值。
     * @return 如果找到匹配的值，返回对应的节点；否则返回 null。
     */
    private Node<E> find(Node<E> node, E value) {
        if (node == null) {
            return null;
        }
        if (value.compareTo(node.value) < 0) {
            return find(node.left, value); // 在左子树中继续查找。
        } else if (value.compareTo(node.value) > 0) {
            return find(node.right, value); // 在右子树中继续查找。
        } else {
            return node; // 找到匹配的节点。
        }
    }

    /**
     * 向二叉搜索树中添加一个新值。
     *
     * @param value 要添加的值。
     */
    @Override
    public void add(E value) {
        root = add(root, value);
    }

    /**
     * 递归添加新值到二叉搜索树中。
     *
     * @param node  当前子树的根节点。
     * @param value 要添加的值。
     * @return 添加后的子树根节点。
     */
    private Node<E> add(Node<E> node, E value) {
        if (node == null) {
            size++; // 元素数量增加。
            return new Node<>(value); // 创建新节点。
        }

        if (value.compareTo(node.value) < 0) {
            node.left = add(node.left, value); // 在左子树中添加。
        } else if (value.compareTo(node.value) > 0) {
            node.right = add(node.right, value); // 在右子树中添加。
        }

        return node; // 返回当前子树的根节点。
    }

    /**
     * 判断二叉搜索树中是否包含指定值。
     *
     * @param value 要检查的值。
     * @return 如果树中包含该值，返回 true；否则返回 false。
     */
    @Override
    public boolean contains(E value) {
        return contains(root, value);
    }

    /**
     * 递归判断二叉搜索树中是否包含指定值。
     *
     * @param node  当前子树的根节点。
     * @param value 要检查的值。
     * @return 如果树中包含该值，返回 true；否则返回 false。
     */
    private boolean contains(Node<E> node, E value) {
        if (node == null) {
            return false;
        }

        if (value.compareTo(node.value) == 0) {
            return true; // 找到匹配的值。
        } else if (value.compareTo(node.value) < 0) {
            return contains(node.left, value); // 在左子树中继续查找。
        } else {
            return contains(node.right, value); // 在右子树中继续查找。
        }
    }

    /**
     * 按照先序遍历（Pre-order Traversal）的方式遍历二叉搜索树。
     * 遍历顺序为：根节点 -> 左子树 -> 右子树。
     */
    @Override
    public void preOrder() {
        preOrder(root);
    }

    /**
     * 递归按照先序遍历的方式遍历二叉搜索树。
     *
     * @param node 当前子树的根节点。
     */
    private void preOrder(Node<E> node) {
        if (node == null) {
            return;
        }
        System.out.print(node.value); // 访问当前节点。
        preOrder(node.left); // 遍历左子树。
        preOrder(node.right); // 遍历右子树。
    }

    /**
     * 按照中序遍历（In-order Traversal）的方式遍历二叉搜索树。
     * 遍历顺序为：左子树 -> 根节点 -> 右子树。
     * 对于二叉搜索树，中序遍历的结果是一个升序排列的序列。
     */
    @Override
    public void inOrder() {
        inOrder(root);
    }

    /**
     * 递归按照中序遍历的方式遍历二叉搜索树。
     *
     * @param node 当前子树的根节点。
     */
    private void inOrder(Node<E> node) {
        if (node == null) {
            return;
        }
        inOrder(node.left); // 遍历左子树。
        System.out.print(node.value); // 访问当前节点。
        inOrder(node.right); // 遍历右子树。
    }

    /**
     * 按照后序遍历（Post-order Traversal）的方式遍历二叉搜索树。
     * 遍历顺序为：左子树 -> 右子树 -> 根节点。
     */
    @Override
    public void postOrder() {
        postOrder(root);
    }

    /**
     * 递归按照后序遍历的方式遍历二叉搜索树。
     *
     * @param node 当前子树的根节点。
     */
    private void postOrder(Node<E> node) {
        if (node == null) {
            return;
        }
        postOrder(node.left); // 遍历左子树。
        postOrder(node.right); // 遍历右子树。
        System.out.print(node.value); // 访问当前节点。
    }

    /**
     * 使用栈实现先序遍历（Pre-order Traversal）。
     */
    public void stackPreOrder() {
        if (root == null) {
            return;
        }

        Stack<Node<E>> stack = new Stack<>();
        stack.push(root);

        while (!stack.isEmpty()) {
            Node<E> pop = stack.pop();
            System.out.print(pop.value); // 访问当前节点。
            if (pop.right != null) {
                stack.push(pop.right); // 将右子节点压入栈。
            }
            if (pop.left != null) {
                stack.push(pop.left); // 将左子节点压入栈。
            }
        }
    }

    /**
     * 按照层序遍历（Level-order Traversal）的方式遍历二叉搜索树。
     * 层序遍历从上到下、从左到右依次访问树中的节点。
     */
    @Override
    public void levelOrder() {
        if (root == null) {
            return;
        }

        Queue<Node<E>> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            Node<E> poll = queue.poll();
            System.out.print(poll.value); // 访问当前节点。
            if (poll.left != null) {
                queue.offer(poll.left); // 将左子节点加入队列。
            }
            if (poll.right != null) {
                queue.offer(poll.right); // 将右子节点加入队列。
            }
        }
    }

    /**
     * 获取二叉搜索树中的最大值。
     *
     * @return 树中的最大值。如果树为空，抛出异常。
     */
    @Override
    public E maximum() {
        return maximum(root).value;
    }

    /**
     * 递归查找二叉搜索树中的最大值。
     *
     * @param node 当前子树的根节点。
     * @return 包含最大值的节点。
     */
    private Node<E> maximum(Node<E> node) {
        if (size == 0) {
            throw new IllegalArgumentException("BST is empty");
        }
        if (node.right == null) {
            return node; // 找到最大值节点。
        }
        return maximum(node.right); // 在右子树中继续查找。
    }

    /**
     * 获取二叉搜索树中的最小值。
     *
     * @return 树中的最小值。如果树为空，抛出异常。
     */
    @Override
    public E minimum() {
        return minimum(root).value;
    }

    /**
     * 递归查找二叉搜索树中的最小值。
     *
     * @param node 当前子树的根节点。
     * @return 包含最小值的节点。
     */
    private Node<E> minimum(Node<E> node) {
        if (size == 0) {
            throw new IllegalArgumentException("BST is empty");
        }
        if (node.left == null) {
            return node; // 找到最小值节点。
        }
        return minimum(node.left); // 在左子树中继续查找。
    }

    /**
     * 删除二叉搜索树中的最小值，并返回该值。
     *
     * @return 被删除的最小值。如果树为空，抛出异常。
     */
    @Override
    public E removeMin() {
        E min = minimum(); // 获取最小值。
        root = removeMin(root); // 删除最小值节点。
        return min;
    }

    /**
     * 递归删除二叉搜索树中的最小值。
     *
     * @param node 当前子树的根节点。
     * @return 删除后的子树根节点。
     */
    private Node<E> removeMin(Node<E> node) {
        if (node.left == null) {
            Node<E> rightNode = node.right; // 获取右子节点。
            node.right = null; // 断开连接。
            size--; // 元素数量减少。
            return rightNode; // 返回右子节点作为新的根节点。
        }

        node.left = removeMin(node.left); // 在左子树中删除最小值。
        return node; // 返回当前子树的根节点。
    }

    /**
     * 删除二叉搜索树中的最大值，并返回该值。
     *
     * @return 被删除的最大值。如果树为空，抛出异常。
     */
    @Override
    public E removeMax() {
        return removeMax(root).value;
    }

    /**
     * 递归删除二叉搜索树中的最大值。
     *
     * @param node 当前子树的根节点。
     * @return 删除后的子树根节点。
     */
    private Node<E> removeMax(Node<E> node) {
        if (node.right == null) {
            Node<E> leftNode = node.left; // 获取左子节点。
            node.left = null; // 断开连接。
            size--; // 元素数量减少。
            return leftNode; // 返回左子节点作为新的根节点。
        }
        node.right = removeMax(node.right); // 在右子树中删除最大值。
        return node; // 返回当前子树的根节点。
    }

    /**
     * 从二叉搜索树中删除指定值的节点。
     *
     * @param value 要删除的值。
     */
    @Override
    public void remove(E value) {
        root = remove(root, value);
    }

    /**
     * 递归从二叉搜索树中删除指定值的节点。
     *
     * @param node  当前子树的根节点。
     * @param value 要删除的值。
     * @return 删除后的子树根节点。
     */
    private Node<E> remove(Node<E> node, E value) {
        if (node == null) {
            return null;
        }
        if (value.compareTo(node.value) < 0) {
            node.left = remove(node.left, value); // 在左子树中删除。
            return node;
        } else if (value.compareTo(node.value) > 0) {
            node.right = remove(node.right, value); // 在右子树中删除。
            return node;
        } else {
            if (node.left == null) {
                Node<E> rightNode = node.right; // 获取右子节点。
                node.right = null; // 断开连接。
                size--; // 元素数量减少。
                return rightNode; // 返回右子节点作为新的根节点。
            } else if (node.right == null) {
                Node<E> leftNode = node.left; // 获取左子节点。
                node.left = null; // 断开连接。
                size--; // 元素数量减少。
                return leftNode; // 返回左子节点作为新的根节点。
            } else {
                // 找到比当前节点大的最小节点，即右子树的最小节点，用这个节点替换待删除的节点。
                Node<E> minRight = minimum(node.right);
                minRight.right = removeMin(node.right); // 删除右子树中的最小节点。
                minRight.left = node.left; // 连接左子树。
                node.left = node.right = null; // 断开连接。
                return minRight; // 返回替换后的节点。
            }
        }
    }

    /**
     * 获取指定节点的父节点。
     *
     * @param node 要查询的节点。
     * @return 如果节点存在且不是根节点，返回其父节点；否则返回 null。
     */
    @Override
    public Node<E> parent(Node<E> node) {
        return parent(root, node);
    }

    /**
     * 递归查找指定节点的父节点。
     *
     * @param root 当前子树的根节点。
     * @param node 要查询的节点。
     * @return 如果节点存在且不是根节点，返回其父节点；否则返回 null。
     */
    private Node<E> parent(Node<E> root, Node<E> node) {
        if (root == null || root.left == node || root.right == node) {
            return root;
        }

        // 在左子树中查找。
        Node<E> left = parent(root.left, node);
        if (left != null) {
            return left;
        }

        // 在右子树中查找。
        Node<E> right = parent(root.right, node);
        //noinspection RedundantIfStatement
        if (right != null) {
            return right;
        }
        return null;
    }

    /**
     * 获取指定节点的前驱节点（即值比该节点小的最大节点）。
     *
     * @param node 要查询的节点。
     * @return 如果前驱节点存在，返回该节点；否则返回 null。
     */
    @Override
    public Node<E> prev(Node<E> node) {
        if (!contains(node.value)) {
            throw new IllegalArgumentException("provided node is null");
        }

        // 有左子树，则前驱节点是左子树的最大元素
        if (node.left != null) {
            return maximum(node.left); // 前驱节点是左子树中的最大节点。
        }

        // 如果没有左子树，需要判断和父节点的关系
        Node<E> parent = parent(node);

        // a.如果是父节点的左孩子，则需要向上查找，直到找到一个节点P，节点P是其父节点Q的右孩子
        while (parent != null && node != parent.right) {
            node = parent;
            parent = parent(node);
        }

        // b.如果是父节点的右边孩子，则前驱节点是父节点
        return parent;
    }

    /**
     * 获取指定节点的后继节点（即值比该节点大的最小节点）。
     *
     * @param node 要查询的节点。
     * @return 如果后继节点存在，返回该节点；否则返回 null。
     */
    @Override
    public Node<E> next(Node<E> node) {
        if (!contains(node.value)) {
            throw new IllegalArgumentException("provided node is null");
        }

        // 有右子树，则后继节点是右子树中的最小元素
        if (node.right != null) {
            return minimum(node.right); // 后继节点是右子树中的最小节点。
        }

        // 如果没有右子树，需要判断和父节点的关系
        Node<E> parent = parent(node);

        // a.如果是父节点的右边，则需要向上查找，直到找到一个节点P，节点P是其父节点Q的左孩子
        while (parent != null && node != parent.left) {
            node = parent;
            parent = parent(node);
        }

        // b.如果是父节点的左边孩子，则后继节点是父节点
        return parent;
    }

    /**
     * 生成二叉搜索树的字符串表示形式。
     *
     * @return 树的字符串表示形式。
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        generateBSTString(root, 0, sb);
        return sb.toString();
    }

    /**
     * 递归生成二叉搜索树的字符串表示形式。
     *
     * @param node  当前子树的根节点。
     * @param depth 当前节点的深度。
     * @param res   存储结果的字符串构建器。
     */
    private void generateBSTString(Node<E> node, int depth, StringBuilder res) {
        if (node == null) {
            res.append(generateDepthString(depth)).append("null\n");
            return;
        }

        res.append(generateDepthString(depth)).append(node.value).append("\n");
        generateBSTString(node.left, depth + 1, res);
        generateBSTString(node.right, depth + 1, res);
    }

    private String generateDepthString(int depth) {
        StringBuilder res = new StringBuilder();
        for (int i = 0; i < depth; i++) {
            res.append("--");
        }
        return res.toString();
    }
}