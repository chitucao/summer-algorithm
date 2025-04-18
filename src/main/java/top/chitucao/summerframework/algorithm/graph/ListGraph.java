package top.chitucao.summerframework.algorithm.graph;

import java.util.*;

import top.chitucao.summerframework.algorithm.heap.Heap;
import top.chitucao.summerframework.algorithm.heap.MinHeap;
import top.chitucao.summerframework.algorithm.unionfind.MapUnionFind;
import top.chitucao.summerframework.algorithm.unionfind.UnionFind;

/**
 * ListGraph
 *
 * @author chitucao(zhonggang.zhu)
 * @version Id: ListGraph.java, v 0.1 2025-04-18 15:11 chitucao Exp $$
 */
public class ListGraph<V, E> implements Graph<V, E> {

    private final Map<V, Vertex<V, E>> vertices       = new HashMap<>();

    private final HashSet<Edge<V, E>>  edges          = new HashSet<>();

    private WeightManager<E>           weightManager;

    private Comparator<Edge<V, E>>     edgeComparator = (Edge<V, E> e1, Edge<V, E> e2) -> weightManager.compare(e1.weight, e2.weight);

    public ListGraph() {
    }

    public ListGraph(WeightManager<E> weightManager) {
        this.weightManager = weightManager;
    }

    /**
     * 获取图中顶点的数量。
     *
     * @return 图中顶点的数量。
     */
    @Override
    public int verticesSize() {
        return vertices.size();
    }

    /**
     * 获取图中边的数量。
     *
     * @return 图中边的数量。
     */
    @Override
    public int edgesSize() {
        return edges.size();
    }

    /**
     * 向图中添加一个顶点。
     *
     * @param v 要添加的顶点。
     */
    @Override
    public void addVertex(V v) {
        if (vertices.containsKey(v)) {
            return;
        }
        vertices.put(v, new Vertex<>(v));
    }

    /**
     * 向图中添加一条无权边。
     *
     * @param from 边的起点。
     * @param to   边的终点。
     */
    @Override
    public void addEdge(V from, V to) {
        addEdge(from, to, null);
    }

    /**
     * 向图中添加一条有权边。
     *
     * @param from   边的起点。
     * @param to     边的终点。
     * @param weight 边的权重。
     */
    @Override
    public void addEdge(V from, V to, E weight) {
        // 获取或创建顶点
        Vertex<V, E> fromVertex = vertices.get(from);
        if (fromVertex == null) {
            fromVertex = new Vertex<>(from);
            vertices.put(from, fromVertex);
        }

        Vertex<V, E> toVertex = vertices.get(to);
        if (toVertex == null) {
            toVertex = new Vertex<>(to);
            vertices.put(to, toVertex);
        }

        // 更新或者新建边，简单点处理是先删除，后新增
        Edge<V, E> edge = new Edge<>(fromVertex, toVertex, weight);
        if (fromVertex.outEdges.remove(edge)) {
            toVertex.inEdges.remove(edge);
            edges.remove(edge);
        }

        fromVertex.outEdges.add(edge);
        toVertex.inEdges.add(edge);
        edges.add(edge);
    }

    /**
     * 从图中移除一个顶点及其关联的所有边。
     *
     * @param v 要移除的顶点。
     */
    @Override
    public void removeVertex(V v) {
        // 删除顶点
        Vertex<V, E> vertex = vertices.remove(v);
        if (vertex == null) {
            return;
        }

        // 删除入边
        for (Iterator<Edge<V, E>> iterator = vertex.inEdges.iterator(); iterator.hasNext();) {
            Edge<V, E> edge = iterator.next();
            // 1.对边的form顶点做删除
            edge.from.outEdges.remove(edge);
            // 2.对边的to顶点做删除（当前顶点）
            iterator.remove();
            // 删除边
            edges.remove(edge);
        }

        // 删除入边
        for (Iterator<Edge<V, E>> iterator = vertex.outEdges.iterator(); iterator.hasNext();) {
            Edge<V, E> edge = iterator.next();
            // 1.对边的form顶点做删除
            edge.to.inEdges.remove(edge);
            // 2.对边的to顶点做删除（当前顶点）
            iterator.remove();
            // 删除边
            edges.remove(edge);
        }
    }

    /**
     * 从图中移除一条边。
     *
     * @param from 边的起点。
     * @param to   边的终点。
     */
    @Override
    public void removeEdge(V from, V to) {
        // 删除顶点
        Vertex<V, E> fromVertex = vertices.remove(from);
        if (fromVertex == null) {
            return;
        }
        Vertex<V, E> toVertex = vertices.remove(to);
        if (toVertex == null) {
            return;
        }

        // 删除边
        Edge<V, E> edge = new Edge<>(fromVertex, toVertex);
        if (fromVertex.outEdges.remove(edge)) {
            toVertex.inEdges.remove(edge);
            edges.remove(edge);
        }
    }

    /**
     * 使用广度优先搜索（BFS）遍历图。
     *
     * @param begin   遍历的起始顶点。
     * @param visitor 遍历时的访问器，用于对每个顶点执行特定操作。
     */
    @Override
    public void bfsTraverse(V begin, VertexVisitor<V> visitor) {
        if (visitor == null) {
            return;
        }

        Vertex<V, E> beginVertex = vertices.get(begin);
        if (beginVertex == null) {
            return;
        }

        // 避免节点被重复访问
        Set<Vertex<V, E>> visitedVertices = new HashSet<>();

        Queue<Vertex<V, E>> queue = new LinkedList<>();
        queue.add(beginVertex);

        while (!queue.isEmpty()) {
            Vertex<V, E> vertex = queue.poll();
            visitedVertices.add(vertex);

            // 这里允许提前退出
            if (!visitor.visit(vertex.value)) {
                return;
            }

            for (Edge<V, E> edge : vertex.outEdges) {
                if (visitedVertices.contains(edge.to)) {
                    continue;
                }

                queue.add(edge.to);
                visitedVertices.add(edge.to);
            }
        }
    }

    /**
     * 使用基于栈的深度优先搜索（DFS）遍历图。
     *
     * @param begin   遍历的起始顶点。
     * @param visitor 遍历时的访问器，用于对每个顶点执行特定操作。
     */
    @Override
    public void dfsStackTraverse(V begin, VertexVisitor<V> visitor) {
        if (visitor == null) {
            return;
        }
        Vertex<V, E> beginVertex = vertices.get(begin);
        if (beginVertex == null) {
            return;
        }

        Set<Vertex<V, E>> visitedVertices = new HashSet<>();

        Stack<Vertex<V, E>> stack = new Stack<>();
        stack.push(beginVertex);

        while (!stack.isEmpty()) {
            Vertex<V, E> vertex = stack.pop();

            visitedVertices.add(vertex);
            if (visitor.visit(vertex.value)) {
                return;
            }

            for (Edge<V, E> edge : vertex.outEdges) {
                if (visitedVertices.contains(edge.to)) {
                    continue;
                }

                // 这里是为了后面能够访问别的边
                stack.push(edge.from);
                stack.push(edge.to);

                // 每次遍历访问一条边
                break;
            }

        }
    }

    /**
     * 使用递归的深度优先搜索（DFS）遍历图。
     *
     * @param begin   遍历的起始顶点。
     * @param visitor 遍历时的访问器，用于对每个顶点执行特定操作。
     */
    @Override
    public void dfsRecurTraverse(V begin, VertexVisitor<V> visitor) {
        if (visitor == null) {
            return;
        }
        Vertex<V, E> beginVertex = vertices.get(begin);
        if (beginVertex == null) {
            return;
        }
        doDfsRecurTraverse(beginVertex, new HashSet<>(), visitor);
    }

    private void doDfsRecurTraverse(Vertex<V, E> vertex, HashSet<Vertex<V, E>> visitedVertices, VertexVisitor<V> vistor) {
        visitedVertices.add(vertex);
        if (!vistor.visit(vertex.value)) {
            return;
        }

        for (Edge<V, E> edge : vertex.outEdges) {
            if (visitedVertices.contains(edge.to)) {
                continue;
            }
            doDfsRecurTraverse(edge.to, visitedVertices, vistor);
        }
    }

    /**
     * 对图进行拓扑排序。如果图存在环，则行为未定义。
     *
     * @return 拓扑排序结果的顶点列表。
     */
    @Override
    public List<V> topologicalSort() {
        List<V> result = new ArrayList<>();

        Queue<Vertex<V, E>> queue = new LinkedList<>(); // 存放入度为0的顶点
        Map<Vertex<V, E>, Integer> ins = new HashMap<>(); // 记录每个顶点的入度（入度为0的不需要统计）

        // 遍历，统计入度，为0的加入队列，不为0的加入入度统计集合
        vertices.forEach((v, vertex) -> {
            int in = vertex.inEdges.size();
            if (in == 0) {
                queue.add(vertex);
            } else {
                ins.put(vertex, in);
            }
        });

        // 遍历入度为0的顶点，找到它关联的顶点，修改关联顶点的入度，减少入度后判断是否加入队列或者统计集合
        while (!queue.isEmpty()) {
            Vertex<V, E> vertex = queue.poll();
            result.add(vertex.value);

            for (Edge<V, E> edge : vertex.outEdges) {
                int toIn = ins.get(edge.to) - 1;
                if (toIn == 0) {
                    queue.add(edge.to);
                } else {
                    // 更新抵达顶点的入度
                    ins.put(edge.to, toIn);
                }
            }
        }

        return result;
    }

    /**
     * 使用 Prim 算法计算图的最小生成树（MST）。
     * -1.基于切分定理
     * -2.Prim 以顶点为中心，适合稠密图
     *
     * @return 最小生成树的边集合。
     */
    @Override
    public Set<EdgeInfo<V, E>> primMst() {
        // 任意选取一个节点
        Iterator<Vertex<V, E>> iterator = vertices.values().iterator();
        if (!iterator.hasNext()) {
            return null;
        }

        Set<EdgeInfo<V, E>> result = new HashSet<>();

        Set<Vertex<V, E>> addedVertices = new HashSet<>(); // 记录已经访问过的顶点，用于去重
        int verticesSize = verticesSize(); // 订单数量，用于判断退出条件

        Vertex<V, E> vertex = iterator.next();
        addedVertices.add(vertex);
        Heap<Edge<V, E>> heap = new MinHeap<>(vertex.outEdges, edgeComparator); // 用于每次取出一个最小的边
        while (!heap.isEmpty() && addedVertices.size() < verticesSize) {
            Edge<V, E> edge = heap.remove();
            if (addedVertices.contains(edge.to)) {
                continue;
            }
            result.add(edge.info());
            addedVertices.add(edge.to);
            // 这里继续加入未纳入的边
            heap.addAll(edge.to.outEdges);
        }

        return result;
    }

    /**
     * 使用 Kruskal 算法计算图的最小生成树（MST）。
     * -1.Kruskal 以边为中心，适合稀疏图
     *
     * @return 最小生成树的边集合。
     */
    @Override
    public Set<EdgeInfo<V, E>> kruskalMst() {
        int edgeSize = vertices.size() - 1; // 最小生成树边的数量等于顶点的数量减1
        if (edgeSize == -1) {
            return null;
        }

        Set<EdgeInfo<V, E>> result = new HashSet<>();

        UnionFind<Vertex<V, E>> uf = new MapUnionFind<>();
        for (Vertex<V, E> vertex : vertices.values()) {
            uf.add(vertex);
        }
        MinHeap<Edge<V, E>> heap = new MinHeap<>(edges, edgeComparator);

        while (!heap.isEmpty() && result.size() < edgeSize) {
            Edge<V, E> edge = heap.remove();
            // 判断边是否已经被加入进来了
            if (uf.connected(edge.from, edge.to)) {
                continue;
            }
            result.add(edge.info());
            uf.union(edge.from, edge.to);
        }

        return result;
    }
}