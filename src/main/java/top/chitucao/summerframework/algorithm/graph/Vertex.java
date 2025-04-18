package top.chitucao.summerframework.algorithm.graph;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * Vertex
 *
 * @author chitucao(zhonggang.zhu)
 * @version Id: Vertex.java, v 0.1 2025-04-18 15:13 chitucao Exp $$
 */
public class Vertex<V, E> {

    V               value;
    Set<Edge<V, E>> inEdges  = new HashSet<>();
    Set<Edge<V, E>> outEdges = new HashSet<>();

    public Vertex(V value) {
        this.value = value;
    }

    @Override
    public boolean equals(Object o) {
        return Objects.equals(value, ((Vertex<V, E>) o).value);
    }

    @Override
    public int hashCode() {
        return value == null ? 0 : value.hashCode();
    }

    @Override
    public String toString() {
        return value == null ? "null" : value.toString();
    }
}