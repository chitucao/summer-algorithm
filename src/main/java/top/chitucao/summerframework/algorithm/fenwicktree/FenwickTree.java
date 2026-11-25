package top.chitucao.summerframework.algorithm.fenwicktree;

/**
 * 树状数组（Fenwick Tree / Binary Indexed Tree）
 *
 * <p>支持在 O(log n) 时间内完成「单点修改」和「区间求和」。
 * 本接口所有方法的下标都与原数组一致，<b>从 0 开始</b>。
 *
 * @author chitucao(zhonggang.zhu)
 * @version Id: FenwickTree.java, v 0.1 2025-04-23 9:48 chitucao Exp $$
 */
public interface FenwickTree {

    /**
     * 单点增量：nums[index] += value
     *
     * @param index 原数组下标，从 0 开始
     * @param value 增量，可以为负数
     */
    void add(int index, int value);

    /**
     * 前缀和：nums[0] + nums[1] + ... + nums[index]（包含 index）
     *
     * @param index 原数组下标，从 0 开始
     * @return 前缀和
     */
    int query(int index);

    /**
     * 区间和：nums[left] + ... + nums[right]（闭区间）
     *
     * @param left  左端点，从 0 开始
     * @param right 右端点，从 0 开始，需满足 left <= right
     * @return 区间和
     */
    int query(int left, int right);

    /**
     * 单点赋值：nums[index] = value
     *
     * @param index 原数组下标，从 0 开始
     * @param value 新值
     */
    void update(int index, int value);

}
