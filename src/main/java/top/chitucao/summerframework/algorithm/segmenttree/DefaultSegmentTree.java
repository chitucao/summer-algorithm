package top.chitucao.summerframework.algorithm.segmenttree;

/**
 * DefaultSegmentTree 是线段树的一个具体实现类。
 * 它实现了 SegmentTree 接口，支持单点更新和区间查询操作。
 * 
 * @param <E> 线段树中存储的元素类型，支持泛型以适应不同的数据类型。
 * 
 * @author chitucao(zhonggang.zhu)
 * @version Id: DefaultSegmentTree.java, v 0.1 2025-04-23 17:56 chitucao Exp $$
 */
public class DefaultSegmentTree<E> implements SegmentTree<E> {

    /**
     * 原始数据数组，用于存储输入的数据。
     */
    private final E[]       data;

    /**
     * 线段树数组，用于存储线段树的节点值。
     */
    private final E[]       tree;

    /**
     * 合并器，用于定义如何合并两个子节点的值。
     */
    private final Merger<E> merger;

    /**
     * 构造函数，初始化线段树。
     * 
     * @param arr 输入的原始数据数组。
     * @param merger 定义了如何合并两个子节点值的合并器。
     */
    public DefaultSegmentTree(E[] arr, Merger<E> merger) {
        this.merger = merger;
        //noinspection unchecked
        data = (E[]) new Object[arr.length];
        System.arraycopy(arr, 0, data, 0, arr.length);
        //noinspection unchecked
        tree = (E[]) new Object[4 * arr.length];
        buildSegmentTree(0, 0, arr.length - 1);
    }

    /**
     * 更新指定索引位置的值，并同步更新线段树。
     * 
     * @param index 要更新的元素索引。
     * @param val 新的值。
     */
    @Override
    public void set(int index, E val) {
        rangeCheck(index);
        data[index] = val;
        set(0, 0, data.length - 1, index, val);
    }

    /**
     * 内部递归方法，用于更新线段树中对应节点的值。
     * 
     * @param treeIndex 当前线段树节点的索引。
     * @param l 当前线段树节点对应的左边界。
     * @param r 当前线段树节点对应的右边界。
     * @param index 要更新的元素索引。
     * @param val 新的值。
     */
    private void set(int treeIndex, int l, int r, int index, E val) {
        if (l == r) {
            tree[treeIndex] = val;
            return;
        }

        int mid = l + (r - l) / 2;

        int leftTreeIndex = leftChild(treeIndex);
        int rightTreeIndex = rightChild(treeIndex);

        if (index >= mid + 1) {
            set(rightTreeIndex, mid + 1, r, index, val);
        } else {
            set(leftTreeIndex, l, mid, index, val);
        }

        tree[treeIndex] = merger.merge(tree[leftTreeIndex], tree[rightTreeIndex]);
    }

    /**
     * 查询指定区间的值。
     * 
     * @param queryL 查询区间的左边界（包含）。
     * @param queryR 查询区间的右边界（包含）。
     * @return 返回查询区间的结果。
     */
    @Override
    public E query(int queryL, int queryR) {
        if (queryL < 0 || queryL >= data.length || queryR < 0 || queryR >= data.length || queryL > queryR) {
            throw new IllegalArgumentException("index is illegal");
        }
        return query(0, 0, data.length - 1, queryL, queryR);
    }

    /**
     * 内部递归方法，用于查询线段树中指定区间的值。
     * 
     * @param treeIndex 当前线段树节点的索引。
     * @param l 当前线段树节点对应的左边界。
     * @param r 当前线段树节点对应的右边界。
     * @param queryL 查询区间的左边界（包含）。
     * @param queryR 查询区间的右边界（包含）。
     * @return 返回查询区间的结果。
     */
    private E query(int treeIndex, int l, int r, int queryL, int queryR) {
        if (l == queryL && r == queryR) {
            return tree[treeIndex];
        }

        int mid = l + (r - l) / 2;
        int leftTreeIndex = leftChild(treeIndex);
        int rightTreeIndex = rightChild(treeIndex);

        if (queryL >= mid + 1) {
            return query(rightTreeIndex, mid + 1, r, queryL, queryR);
        } else if (queryR <= mid) {
            return query(leftTreeIndex, l, mid, queryL, queryR);
        }

        E leftResult = query(leftTreeIndex, l, mid, queryL, mid);
        E rightResult = query(rightTreeIndex, mid + 1, r, mid + 1, queryR);
        return merger.merge(leftResult, rightResult);
    }

    /**
     * 构建线段树。
     * 
     * @param treeIndex 当前线段树节点的索引。
     * @param l 当前线段树节点对应的左边界。
     * @param r 当前线段树节点对应的右边界。
     */
    private void buildSegmentTree(int treeIndex, int l, int r) {
        if (l == r) {
            tree[treeIndex] = data[l];
            return;
        }
        int leftTreeIndex = leftChild(treeIndex);
        int rightTreeIndex = rightChild(treeIndex);

        int mid = l + (r - l) / 2;
        buildSegmentTree(leftTreeIndex, l, mid);
        buildSegmentTree(rightTreeIndex, mid + 1, r);

        tree[treeIndex] = merger.merge(tree[leftTreeIndex], tree[rightTreeIndex]);
    }

    /**
     * 获取当前节点的左子节点索引。
     * 
     * @param index 当前节点的索引。
     * @return 返回左子节点的索引。
     */
    private int leftChild(int index) {
        return 2 * index + 1;
    }

    /**
     * 获取当前节点的右子节点索引。
     * 
     * @param index 当前节点的索引。
     * @return 返回右子节点的索引。
     */
    private int rightChild(int index) {
        return 2 * index + 2;
    }

    /**
     * 检查索引是否合法。
     * 
     * @param index 要检查的索引。
     * @throws IndexOutOfBoundsException 如果索引不合法，则抛出异常。
     */
    private void rangeCheck(int index) {
        if (index < 0 || index >= data.length) {
            throw new IndexOutOfBoundsException("index must >= 0 and < size");
        }
    }

    /**
     * 返回线段树的字符串表示形式。
     * 
     * @return 返回线段树的字符串表示形式。
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        for (int i = 0; i < tree.length; i++) {
            if (tree[i] != null) {
                sb.append(tree[i]);
            } else {
                sb.append("null");
            }
            if (i != tree.length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
        return sb.toString();
    }
}
