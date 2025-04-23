package top.chitucao.summerframework.algorithm.segmenttree;

/**
 * SegmentTree 是一个定义线段树操作的接口。
 * 线段树是一种二叉搜索树，用于存储区间或分段信息。
 * 它可以高效地进行区间查询和单点更新操作。
 *
 * @param <E> 线段树中存储的元素类型，支持泛型以适应不同的数据类型。
 * 
 * @author chitucao(zhonggang.zhu)
 * @version Id: SegmentTree.java, v 0.1 2025-04-23 17:54 chitucao Exp $$
 */
public interface SegmentTree<E> {

    /**
     * 更新线段树中指定索引位置的值。
     * 
     * @param index 要更新的元素索引。
     * @param val    新的值。
     */
    void set(int index, E val);

    /**
     * 查询线段树中指定区间的值。
     * 
     * @param queryL 查询区间的左边界（包含）。
     * @param queryR 查询区间的右边界（包含）。
     * @return 返回查询区间的结果。
     */
    E query(int queryL, int queryR);
}
