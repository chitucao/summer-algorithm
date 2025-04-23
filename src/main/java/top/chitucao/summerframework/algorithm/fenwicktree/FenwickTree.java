package top.chitucao.summerframework.algorithm.fenwicktree;

/**
 * FenwickTree
 *
 * @author chitucao(zhonggang.zhu)
 * @version Id: FenwickTree.java, v 0.1 2025-04-23 9:48 chitucao Exp $$
 */
public interface FenwickTree {

    void add(int index, int value);

    int query(int index);

    int query(int left, int right);

    void update(int index, int value);

}