package top.chitucao.summerframework.algorithm.unionfind.intunionfind;

/**
 * IntUnionFind_QU_R_PS
 * find优化 路径分裂(Path Spliting)
 *
 * @author chitucao(zhonggang.zhu)
 * @version Id: IntUnionFind_QU_R_PS.java, v 0.1 2025-04-22 15:49 chitucao Exp $$
 */
public class IntUnionFind_QU_R_PS extends IntUnionFind_QU_R {

    public IntUnionFind_QU_R_PS(int capacity) {
        super(capacity);
    }

    @Override
    public int find(int v) {
        rangeCheck(v);
        while (v != parents[v]) {
            int p = parents[v];
            parents[v] = parents[parents[v]];
            v = p;
        }
        return v;
    }
}