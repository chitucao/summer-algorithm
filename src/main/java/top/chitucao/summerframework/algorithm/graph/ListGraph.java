package top.chitucao.summerframework.algorithm.graph;

import java.util.*;

import top.chitucao.summerframework.algorithm.heap.Heap;
import top.chitucao.summerframework.algorithm.heap.MinHeap;
import top.chitucao.summerframework.algorithm.unionfind.GenericUnionFind;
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
     *
     * @return 最小生成树的边集合。
     */
    @Override
    public Set<EdgeInfo<V, E>> mst() {
        return primMst();
    }

    /**
     * 使用 Prim 算法计算图的最小生成树（MST）。
     * -1.基于切分定理
     * -2.Prim 以顶点为中心，适合稠密图
     *
     * @return 最小生成树的边集合。
     */
    private Set<EdgeInfo<V, E>> primMst() {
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
    private Set<EdgeInfo<V, E>> kruskalMst() {
        int edgeSize = vertices.size() - 1; // 最小生成树边的数量等于顶点的数量减1
        if (edgeSize == -1) {
            return null;
        }

        Set<EdgeInfo<V, E>> result = new HashSet<>();

        UnionFind<Vertex<V, E>> uf = new GenericUnionFind<>();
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

    /**
     * 计算从指定起点到其他所有顶点的最短路径。
     *
     * @param begin 起点顶点。
     * @return 包含从起点到其他顶点的最短路径信息的映射。
     */
    @Override
    public Map<V, PathInfo<V, E>> shortestPath(V begin) {
        return dijkstraShortestPath(begin);
        //        return bellmanFordShortestPath(begin);
    }

    /**
     * 使用 Dijkstra 算法计算从指定起点到其他所有顶点的最短路径。
     * 
     * @param begin 起点顶点。
     * @return 包含从起点到其他顶点的最短路径信息的映射。
     */
    private Map<V, PathInfo<V, E>> dijkstraShortestPath(V begin) {
        Vertex<V, E> beginVertex = vertices.get(begin);
        if (beginVertex == null) {
            return null; // 如果起点不存在，返回 null。
        }

        Map<V, PathInfo<V, E>> selectedPaths = new HashMap<>(); // 已确定最短路径的顶点集合。
        Map<Vertex<V, E>, PathInfo<V, E>> paths = new HashMap<>(); // 当前候选路径集合。
        paths.put(beginVertex, new PathInfo<>(weightManager.zero())); // 初始化起点到自身的最短路径为 0。

        while (!paths.isEmpty()) {
            Map.Entry<Vertex<V, E>, PathInfo<V, E>> minEntry = getMinPath(paths); // 获取当前候选路径中权重最小的路径。
            Vertex<V, E> minVertex = minEntry.getKey(); // 权重最小路径对应的顶点。
            PathInfo<V, E> minPath = minEntry.getValue(); // 权重最小路径的信息。

            selectedPaths.put(minVertex.value, minPath); // 将该路径加入已确定最短路径集合。
            paths.remove(minVertex); // 从候选路径集合中移除该路径。

            // 对当前顶点的所有出边进行松弛操作。
            for (Edge<V, E> edge : minVertex.outEdges) {
                if (selectedPaths.containsKey(edge.to.value)) {
                    continue; // 如果目标顶点已经确定了最短路径，则跳过松弛操作。
                }
                relaxForDijkstra(edge, minPath, paths); // 执行松弛操作。
            }
        }

        selectedPaths.remove(begin); // 移除起点到自身的路径（通常不需要）。
        return selectedPaths; // 返回从起点到其他顶点的最短路径集合。
    }

    /**
     * 执行 Dijkstra 算法中的松弛操作。
     * 
     * @param edge 当前处理的边。
     * @param fromPath 当前顶点的最短路径信息。
     * @param paths 候选路径集合。
     */
    private void relaxForDijkstra(Edge<V, E> edge, PathInfo<V, E> fromPath, Map<Vertex<V, E>, PathInfo<V, E>> paths) {

        // 计算新的可能最短路径：起点到当前顶点的最短路径 + 边的权重。
        E newWeight = weightManager.add(fromPath.weight, edge.weight);

        // 获取目标顶点的当前最短路径信息。
        PathInfo<V, E> oldPath = paths.get(edge.to);

        // 如果已有路径且新的路径不更优，则无需更新。
        if (oldPath != null && weightManager.compare(newWeight, oldPath.weight) >= 0) {
            return;
        }

        // 如果目标顶点尚未有路径信息，则初始化一个新路径。
        if (oldPath == null) {
            oldPath = new PathInfo<>();
            paths.put(edge.to, oldPath);
        } else {
            oldPath.edgeInfos.clear(); // 清空旧路径的边信息。
        }

        // 更新目标顶点的最短路径信息。
        oldPath.weight = newWeight; // 设置新的最短路径权重。
        oldPath.edgeInfos.addAll(fromPath.edgeInfos); // 添加当前路径的边信息。
        oldPath.edgeInfos.add(edge.info()); // 添加当前边的信息。
    }

    /**
     * 获取候选路径集合中权重最小的路径。
     * 
     * @param paths 候选路径集合。
     * @return 权重最小的路径条目。
     */
    private Map.Entry<Vertex<V, E>, PathInfo<V, E>> getMinPath(Map<Vertex<V, E>, PathInfo<V, E>> paths) {
        Iterator<Map.Entry<Vertex<V, E>, PathInfo<V, E>>> it = paths.entrySet().iterator();
        Map.Entry<Vertex<V, E>, PathInfo<V, E>> minEntry = it.next(); // 初始化为第一个路径条目。

        // 遍历候选路径集合，寻找权重最小的路径。
        while (it.hasNext()) {
            Map.Entry<Vertex<V, E>, PathInfo<V, E>> entry = it.next();
            if (weightManager.compare(entry.getValue().weight, minEntry.getValue().weight) < 0) {
                minEntry = entry; // 更新为更小权重的路径条目。
            }
        }

        return minEntry; // 返回权重最小的路径条目。
    }

    /**
     * 使用 Bellman-Ford 算法计算从指定起点到其他所有顶点的最短路径。
     * 该算法可以处理负权重边，并且能够检测负权环。
     * -1 关键特性
     * --1.1 支持负权边：与Dijkstra算法不同，Bellman-Ford允许边权重为负值
     * --1.2 检测负权环：通过额外一轮松弛操作，可有效识别图中的负权环
     * --1.3 时间复杂度： O(V \times E) ，适用于稀疏图（边数较少）
     *
     * @param begin 起点顶点。
     * @return 包含从起点到其他顶点的最短路径信息的映射。如果存在负权环，则返回 null。
     */
    private Map<V, PathInfo<V, E>> bellmanFordShortestPath(V begin) {
        Vertex<V, E> beginVertex = vertices.get(begin);
        if (beginVertex == null) {
            return null; // 如果起点不存在，返回 null。
        }

        Map<V, PathInfo<V, E>> selectedPaths = new HashMap<>(); // 存储已确定的最短路径。
        selectedPaths.put(begin, new PathInfo<>(weightManager.zero())); // 初始化起点到自身的最短路径为 0。

        int count = vertices.size() - 1; // 需要进行 v - 1 次松弛操作。
        for (int i = 0; i < count; i++) { // 进行 v - 1 次迭代。
            for (Edge<V, E> edge : edges) { // 对每条边进行松弛操作。
                PathInfo<V, E> fromPath = selectedPaths.get(edge.from.value); // 获取起点的最短路径信息。
                if (fromPath == null) {
                    continue; // 如果起点没有最短路径信息，跳过当前边。
                }
                relax(edge, fromPath, selectedPaths); // 执行松弛操作。
            }
        }

        // 检测是否存在负权环。
        for (Edge<V, E> edge : edges) {
            PathInfo<V, E> fromPath = selectedPaths.get(edge.from.value); // 获取起点的最短路径信息。
            if (fromPath == null) {
                continue; // 如果起点没有最短路径信息，跳过当前边。
            }
            if (relax(edge, fromPath, selectedPaths)) { // 再次执行松弛操作，检查是否能进一步优化路径。
                System.out.println("有负权环"); // 如果能进一步优化路径，说明存在负权环。
                return null; // 返回 null 表示存在负权环。
            }
        }

        selectedPaths.remove(begin); // 移除起点到自身的路径（通常不需要）。
        return selectedPaths; // 返回从起点到其他顶点的最短路径集合。
    }

    /**
     * 执行 Bellman-Ford 算法中的松弛操作。
     * 
     * @param edge 当前处理的边。
     * @param fromPath 当前顶点的最短路径信息。
     * @param paths 候选路径集合。
     * @return 如果路径被更新，返回 true；否则返回 false。
     */
    private boolean relax(Edge<V, E> edge, PathInfo<V, E> fromPath, Map<V, PathInfo<V, E>> paths) {
        // 计算新的可能最短路径：起点到当前顶点的最短路径 + 边的权重。
        E newWeight = weightManager.add(fromPath.weight, edge.weight);

        // 获取目标顶点的当前最短路径信息。
        PathInfo<V, E> oldPath = paths.get(edge.to.value);

        // 如果已有路径且新的路径不更优，则无需更新。
        if (oldPath != null && weightManager.compare(newWeight, oldPath.weight) >= 0) {
            return false;
        }

        // 如果目标顶点尚未有路径信息，则初始化一个新路径。
        if (oldPath == null) {
            oldPath = new PathInfo<>();
            paths.put(edge.to.value, oldPath);
        } else {
            oldPath.edgeInfos.clear(); // 清空旧路径的边信息。
        }

        // 更新目标顶点的最短路径信息。
        oldPath.weight = newWeight; // 设置新的最短路径权重。
        oldPath.edgeInfos.addAll(fromPath.edgeInfos); // 添加当前路径的边信息。
        oldPath.edgeInfos.add(edge.info()); // 添加当前边的信息。

        return true; // 返回 true 表示路径被更新。
    }

    /**
     * 计算图中任意两个顶点之间的最短路径。
     *
     * @return 包含任意两个顶点之间最短路径信息的嵌套映射。
     */
    @Override
    public Map<V, Map<V, PathInfo<V, E>>> shortestPath() {
        return floydWarshallShortestPath();
    }

    /**
     * 基于 Floyd-Warshall 算法计算图中任意两个顶点之间的最短路径。
     * 适用于稠密图。算法通过动态规划的思想，
     * 遍历所有顶点对，并尝试通过中间顶点优化路径，最终得到任意两点间的最短路径。
     *
     * @return 包含任意两个顶点之间最短路径信息的嵌套映射。
     */
    private Map<V, Map<V, PathInfo<V, E>>> floydWarshallShortestPath() {
        Map<V, Map<V, PathInfo<V, E>>> paths = new HashMap<>(); // 存储所有顶点对的最短路径信息。

        // 初始化：将图中的每条边作为初始路径。
        for (Edge<V, E> edge : edges) {
            Map<V, PathInfo<V, E>> map = paths.computeIfAbsent(edge.from.value, k -> new HashMap<>());

            PathInfo<V, E> pathInfo = new PathInfo<>(edge.weight); // 创建路径信息对象。
            pathInfo.edgeInfos.add(edge.info()); // 添加当前边的信息。
            map.put(edge.to.value, pathInfo); // 将路径信息存储到映射中。
        }

        // 遍历所有顶点对 (v1, v3)，并通过中间顶点 v2 尝试优化路径。
        vertices.forEach((V v2, Vertex<V, E> vertex2) -> { // 中间顶点 v2。
            vertices.forEach((V v1, Vertex<V, E> vertex1) -> { // 起点 v1。
                vertices.forEach((V v3, Vertex<V, E> vertex3) -> { // 终点 v3。
                    if (v1.equals(v2) || v2.equals(v3) || v1.equals(v3)) {
                        return; // 如果起点、终点或中间顶点重复，跳过当前组合。
                    }

                    // 获取从 v1 到 v2 的路径信息。
                    PathInfo<V, E> path12 = getPathInfo(v1, v2, paths);
                    if (path12 == null) {
                        return; // 如果路径不存在，跳过当前组合。
                    }

                    // 获取从 v2 到 v3 的路径信息。
                    PathInfo<V, E> path23 = getPathInfo(v2, v3, paths);
                    if (path23 == null) {
                        return; // 如果路径不存在，跳过当前组合。
                    }

                    // 获取从 v1 到 v3 的当前路径信息。
                    PathInfo<V, E> path13 = getPathInfo(v1, v3, paths);

                    // 计算通过 v2 的新路径权重。
                    E newWeight = weightManager.add(path12.weight, path23.weight);

                    // 如果已有路径且新的路径不更优，则无需更新。
                    if (path13 != null && weightManager.compare(newWeight, path13.weight) >= 0) {
                        return;
                    }

                    // 更新从 v1 到 v3 的路径信息。
                    if (path13 == null) {
                        path13 = new PathInfo<V, E>(); // 如果路径不存在，创建新路径。
                        paths.get(v1).put(v3, path13);
                    } else {
                        path13.edgeInfos.clear(); // 清空旧路径的边信息。
                    }

                    path13.weight = newWeight; // 设置新的最短路径权重。
                    path13.edgeInfos.addAll(path12.edgeInfos); // 添加从 v1 到 v2 的边信息。
                    path13.edgeInfos.addAll(path23.edgeInfos); // 添加从 v2 到 v3 的边信息。
                });
            });
        });

        return paths; // 返回包含所有顶点对最短路径信息的嵌套映射。
    }

    /**
     * 获取指定顶点对之间的路径信息。
     * 
     * @param from 起点顶点。
     * @param to   终点顶点。
     * @param paths 包含所有顶点对路径信息的嵌套映射。
     * @return 如果路径存在，返回对应的路径信息；否则返回 null。
     */
    private PathInfo<V, E> getPathInfo(V from, V to, Map<V, Map<V, PathInfo<V, E>>> paths) {
        Map<V, PathInfo<V, E>> map = paths.get(from); // 获取起点对应的路径映射。
        return map == null ? null : map.get(to); // 返回终点对应的路径信息。
    }

}