package top.chitucao.summerframework.algorithm.unionfind;

/**
 * UnionFind
 *
 * @author chitucao(zhonggang.zhu)
 * @version Id: UnionFind.java, v 0.1 2025-04-18 17:14 chitucao Exp $$
 */
public interface UnionFind<V> {

    int getSize();

    void add(V p);

    void union(V p, V q);

    V find(V p);

    boolean connected(V p, V q);

}