package top.chitucao.summerframework.algorithm.fenwicktree;

import java.util.Arrays;

/**
 * 树状数组的默认实现
 *
 * <h3>核心思想</h3>
 * <p>内部数组 tree 的下标从 1 开始（tree[0] 不用）。tree[i] 保存原数组中
 * 「以第 i 个元素结尾、长度为 lowBit(i)」这一段的和，即：
 * <pre>
 *   tree[i] = nums[i - lowBit(i)] + ... + nums[i - 1]   （nums 下标从 0 开始）
 * </pre>
 * 例如（n = 8）：
 * <pre>
 *   tree[1] = nums[0]                 lowBit(1) = 1
 *   tree[2] = nums[0..1]              lowBit(2) = 2
 *   tree[3] = nums[2]                 lowBit(3) = 1
 *   tree[4] = nums[0..3]              lowBit(4) = 4
 *   tree[6] = nums[4..5]              lowBit(6) = 2
 *   tree[8] = nums[0..7]              lowBit(8) = 8
 * </pre>
 *
 * <h3>两个基本操作</h3>
 * <ul>
 *   <li>求前缀和：i 不断减去 lowBit(i) 向左跳，把经过的 tree[i] 累加。
 *       例如前 7 个元素的和 = tree[7] + tree[6] + tree[4]</li>
 *   <li>单点修改：i 不断加上 lowBit(i) 向上跳，所有覆盖该位置的 tree[i] 都要加上增量。
 *       例如修改第 3 个元素，需要更新 tree[3]、tree[4]、tree[8]</li>
 * </ul>
 * 每次跳跃都会去掉或进位一个二进制位，所以最多跳 log n 次。
 *
 * <h3>复杂度</h3>
 * <ul>
 *   <li>构建：O(n)</li>
 *   <li>单点修改 / 前缀和 / 区间和：O(log n)</li>
 *   <li>空间：O(n)</li>
 * </ul>
 *
 * <p>对外方法的下标都从 0 开始，内部会转换为从 1 开始的树下标。
 *
 * @author chitucao(zhonggang.zhu)
 * @version Id: DefaultFenwickTree.java, v 0.1 2025-04-23 9:49 chitucao Exp $$
 */
public class DefaultFenwickTree implements FenwickTree {

    /** 原数组的副本，update 时需要知道旧值才能算出增量 */
    private final int[] nums;

    /** 树状数组，下标从 1 开始，长度为 n + 1，tree[0] 不使用 */
    private final int[] tree;

    /**
     * 用原数组构建树状数组，时间复杂度 O(n)
     *
     * <p>做法：先让 tree[i] = nums[i - 1]，然后从左到右，把每个节点的值加到它的父节点
     * i + lowBit(i) 上。处理到 i 时，所有比 i 小的子节点都已经把值加进来了，
     * 所以 tree[i] 已经是最终结果，可以安全地再加给父节点。
     *
     * <p>相比逐个调用 add 的 O(n log n)，这种方式每个节点只处理一次。
     *
     * @param nums 原数组，内部会复制一份，不会修改调用方的数组
     */
    public DefaultFenwickTree(int[] nums) {
        this.nums = Arrays.copyOf(nums, nums.length);
        this.tree = new int[nums.length + 1];
        for (int i = 1; i < tree.length; i++) {
            tree[i] += nums[i - 1];
            int parent = i + lowBit(i);
            if (parent < tree.length) {
                tree[parent] += tree[i];
            }
        }
    }

    @Override
    public void add(int index, int value) {
        checkIndex(index);
        nums[index] += value;
        addInternal(index + 1, value);
    }

    @Override
    public int query(int index) {
        checkIndex(index);
        // 0 开始的下标 index，对应前 index + 1 个元素
        return prefixSum(index + 1);
    }

    @Override
    public int query(int left, int right) {
        checkIndex(left);
        checkIndex(right);
        if (left > right) {
            throw new IllegalArgumentException("left(" + left + ") > right(" + right + ")");
        }
        // sum(nums[left..right]) = 前 right + 1 个元素的和 - 前 left 个元素的和
        return prefixSum(right + 1) - prefixSum(left);
    }

    @Override
    public void update(int index, int value) {
        checkIndex(index);
        // 赋值转换为增量：新值 - 旧值
        addInternal(index + 1, value - nums[index]);
        nums[index] = value;
    }

    /**
     * 从树下标 i 开始向上更新：i 不断加 lowBit(i)，直到越界
     *
     * @param i     树下标，从 1 开始
     * @param delta 增量
     */
    private void addInternal(int i, int delta) {
        while (i < tree.length) {
            tree[i] += delta;
            i += lowBit(i);
        }
    }

    /**
     * 求前 count 个元素的和：i 不断减 lowBit(i)，直到 0
     *
     * @param count 元素个数，0 表示空前缀，返回 0
     * @return nums[0] + ... + nums[count - 1]
     */
    private int prefixSum(int count) {
        int sum = 0;
        int i = count;
        while (i > 0) {
            sum += tree[i];
            i -= lowBit(i);
        }
        return sum;
    }

    /**
     * 取 x 二进制表示中最低位的 1 所代表的值，例如 lowBit(6) = lowBit(0b110) = 2
     *
     * <p>原理：-x 是 x 的补码（按位取反再加 1），与 x 相与后只保留最低位的 1。
     */
    private int lowBit(int x) {
        return x & (-x);
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= nums.length) {
            throw new IndexOutOfBoundsException("index: " + index + ", size: " + nums.length);
        }
    }

    /**
     * 输出原数组和树数组（树数组从下标 1 开始），方便调试和学习
     */
    @Override
    public String toString() {
        return "nums=" + Arrays.toString(nums) + ", tree=" + Arrays.toString(Arrays.copyOfRange(tree, 1, tree.length));
    }
}
