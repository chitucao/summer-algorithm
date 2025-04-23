package top.chitucao.summerframework.algorithm.fenwicktree;

/**
 * DefaultFenwickTree
 *
 * @author chitucao(zhonggang.zhu)
 * @version Id: DefaultFenwickTree.java, v 0.1 2025-04-23 9:49 chitucao Exp $$
 */
public class DefaultFenwickTree implements FenwickTree {

    private final int[] nums;
    private final int[] tree;

    public DefaultFenwickTree(int[] nums) {
        this.nums = nums;
        this.tree = new int[nums.length + 1];
        for (int i = 1; i < tree.length; i++) {
            add(i, nums[i - 1]);
        }
    }

    @Override
    public void add(int index, int value) {
        while (index < tree.length) {
            tree[index] += value;
            index += lowBit(index);
        }
    }

    @Override
    public int query(int index) {
        int sum = 0;
        while (index > 0) {
            sum += tree[index];
            index -= lowBit(index);
        }
        return sum;
    }

    @Override
    public int query(int left, int right) {
        int a = query(right + 1);
        int b = query(left);
        return query(right + 1) - query(left);
    }

    @Override
    public void update(int index, int value) {
        add(index + 1, value - nums[index]);
        nums[index] = value;
    }

    private int lowBit(int x) {
        return x & (-x);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        for (int i = 0; i < tree.length; i++) {
            if (tree[i] != 0) {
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