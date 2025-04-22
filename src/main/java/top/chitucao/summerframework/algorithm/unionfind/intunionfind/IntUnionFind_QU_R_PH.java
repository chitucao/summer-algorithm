package top.chitucao.summerframework.algorithm.unionfind.intunionfind;

/**
 * IntUnionFind_QU_R_PH
 * find优化 路径减半(Path Halving)
 *
 * @author chitucao(zhonggang.zhu)
 * @version Id: IntUnionFind_QU_R_PH.java, v 0.1 2025-04-22 15:49 chitucao Exp $$
 */
public class IntUnionFind_QU_R_PH extends IntUnionFind_QU_R {

    public IntUnionFind_QU_R_PH(int capacity) {
        super(capacity);
    }

    @Override
    public int find(int v) {
        rangeCheck(v);
        while (v != parents[v]) {
            parents[v] = parents[parents[v]];
            v = parents[v];
        }
        return v;
    }
}