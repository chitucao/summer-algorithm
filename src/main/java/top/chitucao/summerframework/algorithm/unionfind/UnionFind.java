package top.chitucao.summerframework.algorithm.unionfind;

/**
 * UnionFind 是一个并查集（Disjoint Set Union, DSU）接口，用于高效地管理动态连通性问题。
 * 并查集是一种数据结构，支持以下操作：
 * - 添加元素。
 * - 合并两个元素所在的集合。
 * - 查找某个元素所属的集合。
 * - 判断两个元素是否属于同一个集合。
 *
 * @param <V> 集合中元素的数据类型，支持泛型以适应不同类型的元素。
 * @author chitucao(zhonggang.zhu)
 * @version Id: UnionFind.java, v 0.1 2025-04-18 17:14 chitucao Exp $$
 */
public interface UnionFind<V> {

    /**
     * 向并查集中添加一个新元素。
     * 如果该元素已存在，则不进行任何操作。
     *
     * @param p 要添加的新元素。
     */
    void add(V p);

    /**
     * 合并两个元素所在的集合。
     * 如果两个元素已经属于同一个集合，则不进行任何操作。
     *
     * @param p 第一个元素。
     * @param q 第二个元素。
     */
    void union(V p, V q);

    /**
     * 查找指定元素所在的集合的代表元素。
     * 通常返回的结果是该集合的根节点。
     *
     * @param p 要查找的元素。
     * @return 指定元素所在集合的代表元素。
     */
    V find(V p);

    /**
     * 判断两个元素是否属于同一个集合。
     *
     * @param p 第一个元素。
     * @param q 第二个元素。
     * @return 如果两个元素属于同一个集合，返回 true；否则返回 false。
     */
    boolean connected(V p, V q);
}
