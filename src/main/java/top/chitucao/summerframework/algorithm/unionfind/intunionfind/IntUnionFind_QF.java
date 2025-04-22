package top.chitucao.summerframework.algorithm.unionfind.intunionfind;

/**
 * IntUnionFind_QF
 * 快速查找
 *
 * @author chitucao(zhonggang.zhu)
 * @version Id: IntUnionFind_QF.java, v 0.1 2025-04-22 15:33 chitucao Exp $$
 */
public class IntUnionFind_QF extends IntUnionFind {

    public IntUnionFind_QF(int capacity) {
        super(capacity);
    }

    /**
     * 合并两个元素所在的集合。
     * 如果两个元素已经属于同一个集合，则不进行任何操作。
     *
     * @param p 第一个元素。
     * @param q 第二个元素。
     */
    @Override
    public void union(int p, int q) {
        int p1 = find(p);
        int p2 = find(q);
        if (p1 == p2) {
            return;
        }

        for (int i = 0; i < parents.length; i++) {
            if (parents[i] == p1) {
                parents[i] = p2;
            }
        }
    }

    /**
     * 查找指定元素所在的集合的代表元素。
     * 通常返回的结果是该集合的根节点。
     *
     * @param p 要查找的元素。
     * @return 指定元素所在集合的代表元素。
     */
    @Override
    public int find(int p) {
        rangeCheck(p);
        return parents[p];
    }
}