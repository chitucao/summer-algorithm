package top.chitucao.summerframework.algorithm.unionfind;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * MapUnionFind
 *
 * @author chitucao(zhonggang.zhu)
 * @version Id: MapUnionFind.java, v 0.1 2025-04-18 17:29 chitucao Exp $$
 */
public class MapUnionFind<V> implements UnionFind<V> {

    private final Map<V, Node<V>> nodes;

    public MapUnionFind() {
        this.nodes = new HashMap<>();
    }

    public MapUnionFind(V[] elements) {
        this.nodes = new HashMap<>();
        for (V element : elements) {
            add(element);
        }
    }

    public MapUnionFind(Collection<V> elements) {
        this.nodes = new HashMap<>();
        for (V element : elements) {
            add(element);
        }
    }

    @Override
    public void add(V p) {
        if (nodes.containsKey(p)) {
            return;
        }
        nodes.put(p, new Node<>(p));
    }

    @Override
    public int getSize() {
        return nodes.size();
    }

    @Override
    public void union(V p, V q) {
        Node<V> pn = findNode(p);
        Node<V> qn = findNode(q);
        if (pn == null || qn == null) {
            return;
        }
        if (Objects.equals(pn.value, qn.value)) {
            return;
        }
        if (pn.rank < qn.rank) {
            pn.parent = qn;
        } else if (pn.rank > qn.rank) {
            qn.parent = pn;
        } else {
            pn.parent = qn;
            qn.rank += 1;
        }
    }

    @Override
    public V find(V p) {
        Node<V> node = findNode(p);
        return node == null ? null : node.value;
    }

    @Override
    public boolean connected(V p, V q) {
        V pv = find(p);
        V qv = find(q);
        return Objects.nonNull(pv) && Objects.nonNull(qv) && Objects.equals(pv, qv);
    }

    private Node<V> findNode(V v) {
        Node<V> node = nodes.get(v);
        if (node == null) {
            return null;
        }
        // 这里压缩路径了
        while (!Objects.equals(node.value, node.parent.value)) {
            node.parent = node.parent.parent;
            node = node.parent;
        }
        return node;
    }

    private static class Node<V> {
        V       value;
        Node<V> parent;
        int     rank;

        Node(V value) {
            this.value = value;
            this.parent = this;
            this.rank = 1;
        }
    }
}