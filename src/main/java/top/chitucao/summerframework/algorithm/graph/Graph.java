package top.chitucao.summerframework.algorithm.graph;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 图（Graph）接口定义了一组操作方法，用于实现图数据结构的基本功能。
 * 图是一种由顶点（Vertex）和边（Edge）组成的数据结构，广泛应用于网络建模、路径规划等领域。
 *
 * @param <V> 图中顶点的数据类型，支持泛型以适应不同类型的顶点。
 * @param <E> 图中边权重的数据类型，支持泛型以适应不同类型的权重。
 * @author chitucao(zhonggang.zhu)
 * @version Id: Graph.java, v 0.1 2025-04-18 15:03 chitucao Exp $$
 */
public interface Graph<V, E> {

    /**
     * 获取图中顶点的数量。
     *
     * @return 图中顶点的数量。
     */
    int verticesSize();

    /**
     * 获取图中边的数量。
     *
     * @return 图中边的数量。
     */
    int edgesSize();

    /**
     * 向图中添加一个顶点。
     *
     * @param v 要添加的顶点。
     */
    void addVertex(V v);

    /**
     * 向图中添加一条无权边。
     *
     * @param from 边的起点。
     * @param to 边的终点。
     */
    void addEdge(V from, V to);

    /**
     * 向图中添加一条有权边。
     *
     * @param from 边的起点。
     * @param to 边的终点。
     * @param weight 边的权重。
     */
    void addEdge(V from, V to, E weight);

    /**
     * 从图中移除一个顶点及其关联的所有边。
     *
     * @param v 要移除的顶点。
     */
    void removeVertex(V v);

    /**
     * 从图中移除一条边。
     *
     * @param from 边的起点。
     * @param to 边的终点。
     */
    void removeEdge(V from, V to);

    /**
     * 使用广度优先搜索（BFS）遍历图。
     *
     * @param begin 遍历的起始顶点。
     * @param visitor 遍历时的访问器，用于对每个顶点执行特定操作。
     */
    void bfsTraverse(V begin, VertexVisitor<V> visitor);

    /**
     * 使用基于栈的深度优先搜索（DFS）遍历图。
     *
     * @param begin 遍历的起始顶点。
     * @param visitor 遍历时的访问器，用于对每个顶点执行特定操作。
     */
    void dfsStackTraverse(V begin, VertexVisitor<V> visitor);

    /**
     * 使用递归的深度优先搜索（DFS）遍历图。
     *
     * @param begin 遍历的起始顶点。
     * @param visitor 遍历时的访问器，用于对每个顶点执行特定操作。
     */
    void dfsRecurTraverse(V begin, VertexVisitor<V> visitor);

    /**
     * 对图进行拓扑排序。如果图存在环，则行为未定义。
     *
     * @return 拓扑排序结果的顶点列表。
     */
    List<V> topologicalSort();

    /**
     * 使用 Prim 算法计算图的最小生成树（MST）。
     *
     * @return 最小生成树的边集合。
     */
    Set<EdgeInfo<V, E>> mst();

    /**
     * 计算从指定起点到其他所有顶点的最短路径。
     *
     * @param begin 起点顶点。
     * @return 包含从起点到其他顶点的最短路径信息的映射。
     */
    Map<V, PathInfo<V, E>> shortestPath(V begin);

    /**
     * 计算图中任意两个顶点之间的最短路径。
     *
     * @return 包含任意两个顶点之间最短路径信息的嵌套映射。
     */
    Map<V, Map<V, PathInfo<V, E>>> shortestPath();
}
