package top.chitucao.summerframework.algorithm.unionfind.intunionfind;

/**
 * IntUnionFind_QU_R_PC
 * find优化 路径压缩(Path Compression) 递归
 *
 * @author chitucao(zhonggang.zhu)
 * @version Id: IntUnionFind_QU_R_PC.java, v 0.1 2025-04-22 15:48 chitucao Exp $$
 */
public class IntUnionFind_QU_R_PC extends IntUnionFind_QU_R {

    public IntUnionFind_QU_R_PC(int capacity) {
        super(capacity);
    }

    @Override
    public int find(int v) { // v == 1, parents[v] == 2
        rangeCheck(v);
        if (parents[v] != v) {
            parents[v] = find(parents[v]);
        }
        return parents[v];
    }

}