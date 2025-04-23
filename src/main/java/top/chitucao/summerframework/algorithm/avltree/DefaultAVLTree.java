package top.chitucao.summerframework.algorithm.avltree;

import java.util.ArrayList;
import java.util.List;

/**
 * DefaultAVLTree
 *
 * @author chitucao(zhonggang.zhu)
 * @version Id: DefaultAVLTree.java, v 0.1 2025-04-23 15:28 chitucao Exp $$
 */
public class DefaultAVLTree<K extends Comparable<K>, V> implements AVLTree<K, V> {

    private Node<K, V> root;
    private int        size;

    public DefaultAVLTree() {
        this.root = null;
        this.size = 0;
    }

    @Override
    public int getSize() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public void add(K key, V val) {
        root = add(root, key, val);
    }

    private Node<K, V> add(Node<K, V> node, K key, V val) {
        // 递归终止条件
        if (node == null) {
            size++;
            return new Node<>(key, val);
        }

        if (key.compareTo(node.key) < 0) {
            node.left = add(node.left, key, val);
        } else if (key.compareTo(node.key) > 0) {
            node.right = add(node.right, key, val);
        } else {
            node.val = val;
        }

        // 更新高度
        node.height = 1 + Math.max(getHeight(node.left), getHeight(node.right));

        // 判断平衡因子
        int balanceFactor = getBalanceFactor(node);

        // 维护平衡，四种情况
        // LL 当前节点的平衡因子>1并且左节点的平衡因子>=0
        // LL 右旋
        if (balanceFactor > 1 && getBalanceFactor(node.left) >= 0) {
            return rightRotate(node);
        }

        // RR 当前节点的平衡因子<-1并且右节点的平衡因子<=0
        // RR 左旋
        if (balanceFactor < -1 && getBalanceFactor(node.right) <= 0) {
            return leftRotate(node);
        }

        // LR 当前节点的平衡因子大于1并且左节点的平衡因子<0
        // LR 先对左孩子左旋转换成LL，然后右旋
        if (balanceFactor > 1 && getBalanceFactor(node.left) < 0) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // RR 当前节点的平衡因子小于-1并且右节点的平衡因子>0
        // RL 先对右孩子右旋转换成RR，然后左旋
        if (balanceFactor < -1 && getBalanceFactor(node.right) > 0) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    // 对节点y进行向右旋转操作，返回旋转后新的根节点x
    //        y                              x
    //       / \                           /   \
    //      x   T4     向右旋转 (y)        z     y
    //     / \       - - - - - - - ->    / \   / \
    //    z   T3                       T1  T2 T3 T4
    //   / \
    // T1   T2
    // LL右旋
    private Node<K, V> rightRotate(Node<K, V> y) {
        Node<K, V> x = y.left;
        Node<K, V> T3 = x.right;

        x.right = y;
        y.left = T3;

        // 维护x和y的高度
        y.height = Math.max(getHeight(y.left), getHeight(y.right)) + 1;
        x.height = Math.max(getHeight(x.left), getHeight(x.right)) + 1;

        return x;
    }

    // 对节点y进行向左旋转操作，返回旋转后新的根节点x
    //    y                             x
    //  /  \                          /   \
    // T1   x      向左旋转 (y)       y     z
    //     / \   - - - - - - - ->   / \   / \
    //   T2  z                     T1 T2 T3 T4
    //      / \
    //     T3 T4
    // RR左旋
    private Node<K, V> leftRotate(Node<K, V> y) {
        Node<K, V> x = y.right;
        Node<K, V> T2 = x.left;

        x.left = y;
        y.right = T2;

        // 维护x和y的高度
        y.height = Math.max(getHeight(y.left), getHeight(y.right)) + 1;
        x.height = Math.max(getHeight(x.left), getHeight(x.right)) + 1;

        return x;
    }

    @Override
    public V get(K key) {
        Node<K, V> retNode = getNode(root, key);
        return retNode == null ? null : retNode.val;
    }

    private Node<K, V> getNode(Node<K, V> node, K key) {
        if (node == null) {
            return null;
        }
        if (key.compareTo(node.key) < 0) {
            return getNode(node.left, key);
        } else if (key.compareTo(node.key) > 0) {
            return getNode(node.right, key);
        } else {
            return node;
        }
    }

    @Override
    public void set(K key, V val) {
        Node<K, V> node = getNode(root, key);
        if (node == null) {
            throw new IllegalArgumentException("set failed, node cann't find");
        }
        node.val = val;
    }

    @Override
    public V remove(K key) {
        Node<K, V> node = getNode(root, key);
        if (node != null) {
            root = remove(root, key);
            return node.val;
        }
        return null;
    }

    private Node<K, V> remove(Node<K, V> node, K key) {
        // 递归终止条件
        if (node == null) {
            return null;
        }

        // 声明返回节点
        Node<K, V> retNode;
        if (key.compareTo(node.key) < 0) {
            node.left = remove(node.left, key);
            //            return node;
            retNode = node;

        } else if (key.compareTo(node.key) > 0) {
            node.right = remove(node.right, key);
            //            return node;
            retNode = node;
        } else {
            // 考虑到可能的简单场景，待删除节点的左子树或者右子树有一个为空
            if (node.left == null) {
                Node<K, V> rightNode = node.right;
                node.right = null;
                size--;
                //                return rightNode;
                retNode = rightNode;
            } else if (node.right == null) {
                Node<K, V> leftNode = node.left;
                node.left = null;
                size--;
                //                return leftNode;
                retNode = leftNode;
            } else {
                // 两个子节点都不为空，用右节点的最小节点替换待删除节点
                Node<K, V> minRight = minimum(node.right);
                //            minRight.right = removeMin(node.right);
                minRight.right = remove(node.right, minRight.key);
                minRight.left = node.left;
                node.left = node.right = null;
                //            return minRight;
                retNode = minRight;
            }
        }

        if (retNode == null) {
            return null;
        }

        // 维护高度、平衡因子
        // 注意治理是维护返回对象的
        retNode.height = 1 + Math.max(getHeight(retNode.left), getHeight(retNode.right));
        int balanceFactor = getBalanceFactor(retNode);

        // LL 执行右旋
        if (balanceFactor > 1 && getBalanceFactor(retNode.left) >= 0) {
            return rightRotate(retNode);
        }

        // RR 执行左旋
        if (balanceFactor < -1 && getBalanceFactor(retNode.right) <= 0) {
            return leftRotate(retNode);
        }

        // LR，先对左孩子执行左旋转换成LL，然后对该节点执行右旋
        if (balanceFactor > 1 && getBalanceFactor(retNode.left) < 0) {
            retNode.left = leftRotate(retNode.left);
            return rightRotate(retNode);
        }

        // RL,先对右孩子执行右旋转换成RR，然后对该节点执行左旋
        if (balanceFactor < -1 && getBalanceFactor(retNode.right) > 0) {
            retNode.right = rightRotate(retNode.right);
            return leftRotate(retNode);
        }

        return retNode;
    }

    private Node<K, V> minimum(Node<K, V> node) {
        // 递归终止条件
        if (node.left == null) {
            return node;
        }
        return minimum(node.left);
    }

    @Override
    public boolean contains(K key) {
        return get(key) != null;
    }

    @Override
    public boolean isBST() {
        List<K> keys = new ArrayList<>();
        inOrder(root, keys);
        for (int i = 1; i < keys.size(); i++) {
            if (keys.get(i).compareTo(keys.get(i - 1)) < 0) {
                return false;
            }
        }
        return true;
    }

    private void inOrder(Node<K, V> node, List<K> keys) {
        if (node == null) {
            return;
        }
        inOrder(node.left, keys);
        keys.add(node.key);
        inOrder(node.right, keys);
    }

    @Override
    public boolean isBalanced() {
        return isBalanced(root);
    }

    private boolean isBalanced(Node<K, V> node) {
        if (node == null) {
            return true;
        }

        int balanceFactor = getBalanceFactor(node);
        if (Math.abs(balanceFactor) > 1) {
            return false;
        }

        return isBalanced(node.left) && isBalanced(node.right);
    }

    private int getBalanceFactor(Node<K, V> node) {
        if (node == null) {
            return 0;
        }
        return getHeight(node.left) - getHeight(node.right);
    }

    private int getHeight(Node<K, V> node) {
        if (node == null) {
            return 0;
        }
        return node.height;
    }
}