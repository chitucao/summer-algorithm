package top.chitucao.summerframework.algorithm.unionfind.intunionfind;

import java.util.Arrays;

/**
 * IntUnionFind_QU_S
 * 基于size优化树节点高度
 *
 * @author chitucao(zhonggang.zhu)
 * @version Id: IntUnionFind_QU_S.java, v 0.1 2025-04-22 15:50 chitucao Exp $$
 */
public class IntUnionFind_QU_S extends IntUnionFind_QU {
    private final int[] sizes;

    public IntUnionFind_QU_S(int capacity) {
        super(capacity);

        sizes = new int[capacity];
        Arrays.fill(sizes, 1);
    }

    /**
     * 将v1的根节点嫁接到v2的根节点上
     */
    @Override
    public void union(int v1, int v2) {
        int p1 = find(v1);
        int p2 = find(v2);
        if (p1 == p2) {
            return;
        }

        if (sizes[p1] < sizes[p2]) {
            parents[p1] = p2;
            sizes[p2] += sizes[p1];
        } else {
            parents[p2] = p1;
            sizes[p1] += sizes[p2];
        }
    }

}
