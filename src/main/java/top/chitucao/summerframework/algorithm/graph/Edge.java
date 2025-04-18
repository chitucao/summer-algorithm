package top.chitucao.summerframework.algorithm.graph;

import java.util.Objects;

/**
 * Edge
 *
 * @author chitucao(zhonggang.zhu)
 * @version Id: Edge.java, v 0.1 2025-04-18 15:13 chitucao Exp $$
 */
public class Edge<V, E> {

    Vertex<V, E> from;
    Vertex<V, E> to;
    E            weight;

    public Edge(Vertex<V, E> from, Vertex<V, E> to, E weight) {
        this.from = from;
        this.to = to;
        this.weight = weight;
    }

    public Edge(Vertex<V, E> from, Vertex<V, E> to) {
        this.from = from;
        this.to = to;
    }

    EdgeInfo<V, E> info() {
        return new EdgeInfo<>(from.value, to.value, weight);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true; // 检查是否为同一对象
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false; // 检查非空及类型一致性
        }
        //noinspection unchecked
        Edge<V, E> another = (Edge<V, E>) obj;
        return Objects.equals(from, another.from) && Objects.equals(to, another.to);
    }

    @Override
    public int hashCode() {
        return from.hashCode() * 31 + to.hashCode();
    }

    @Override
    public String toString() {
        return "Edge [" + "from=" + from + ", to=" + to + ", weight=" + weight + ']';
    }
}