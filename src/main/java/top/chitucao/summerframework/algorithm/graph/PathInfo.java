package top.chitucao.summerframework.algorithm.graph;

import java.util.LinkedList;
import java.util.List;

/**
 * PathInfo
 *
 * @author chitucao(zhonggang.zhu)
 * @version Id: PathInfo.java, v 0.1 2025-04-22 14:20 chitucao Exp $$
 */
public class PathInfo<V, E> {
    protected E                    weight;
    protected List<EdgeInfo<V, E>> edgeInfos = new LinkedList<>();

    public PathInfo() {
    }

    public PathInfo(E weight) {
        this.weight = weight;
    }

    public E getWeight() {
        return weight;
    }

    public void setWeight(E weight) {
        this.weight = weight;
    }

    public List<EdgeInfo<V, E>> getEdgeInfos() {
        return edgeInfos;
    }

    public void setEdgeInfos(List<EdgeInfo<V, E>> edgeInfos) {
        this.edgeInfos = edgeInfos;
    }

    @Override
    public String toString() {
        return "PathInfo [weight=" + weight + ", edgeInfos=" + edgeInfos + "]";
    }
}