package top.chitucao.summerframework.algorithm.unionfind.intunionfind;

import java.util.Arrays;

/**
 * IntUnionFind_QU_R
 * 基于rank优化树节点高度
 *
 * @author chitucao(zhonggang.zhu)
 * @version Id: IntUnionFind_QU_R.java, v 0.1 2025-04-22 15:45 chitucao Exp $$
 */
public class IntUnionFind_QU_R extends IntUnionFind_QU {
    private final int[] ranks;

    public IntUnionFind_QU_R(int capacity) {
        super(capacity);

        ranks = new int[capacity];
        Arrays.fill(ranks, 1);
    }

    @Override
    public void union(int v1, int v2) {
        int p1 = find(v1);
        int p2 = find(v2);
        if (p1 == p2) {
            return;
        }

        if (ranks[p1] < ranks[p2]) {
            parents[p1] = p2;
        } else if (ranks[p1] > ranks[p2]) {
            parents[p2] = p1;
        } else {
            parents[p1] = p2;
            ranks[p2] += 1;
        }
    }
}
