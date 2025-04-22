package top.chitucao.summerframework.algorithm.unionfind.intunionfind;

import java.util.Objects;

/**
 * IntUnionFind
 *
 * @author chitucao(zhonggang.zhu)
 * @version Id: IntUnionFind.java, v 0.1 2025-04-22 15:28 chitucao Exp $$
 */
public abstract class IntUnionFind {
    protected int[] parents;

    public IntUnionFind(int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException("capacity must be >= 1");
        }

        parents = new int[capacity];
        for (int i = 0; i < parents.length; i++) {
            parents[i] = i;
        }
    }

    /**
    * 合并两个元素所在的集合。
    * 如果两个元素已经属于同一个集合，则不进行任何操作。
    *
    * @param p 第一个元素。
    * @param q 第二个元素。
    */
    public abstract void union(int p, int q);

    /**
     * 查找指定元素所在的集合的代表元素。
     * 通常返回的结果是该集合的根节点。
     *
     * @param p 要查找的元素。
     * @return 指定元素所在集合的代表元素。
     */
    public abstract int find(int p);

    /**
    * 判断两个元素是否属于同一个集合。
    *
    * @param p 第一个元素。
    * @param q 第二个元素。
    * @return 如果两个元素属于同一个集合，返回 true；否则返回 false。
    */
    public boolean connected(int p, int q) {
        return Objects.equals(find(p), find(q));
    }

    protected void rangeCheck(int v) {
        if (v < 0 || v >= parents.length) {
            throw new IllegalArgumentException("v is out of bounds");
        }
    }
}