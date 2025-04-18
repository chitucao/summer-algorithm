package top.chitucao.summerframework.algorithm.graph;

import java.util.Objects;

/**
 * EdgeInfo
 *
 * @author chitucao(zhonggang.zhu)
 * @version Id: EdgeInfo.java, v 0.1 2025-04-18 15:07 chitucao Exp $$
 */
public class EdgeInfo<V, E> {

    private V from;
    private V to;
    private E weight;

    public EdgeInfo() {
    }

    public EdgeInfo(V from, V to, E weight) {
        this.from = from;
        this.to = to;
        this.weight = weight;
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
        EdgeInfo<V, E> another = (EdgeInfo<V, E>) obj;
        return Objects.equals(from, another.from) && Objects.equals(to, another.to);
    }

    @Override
    public int hashCode() {
        return from.hashCode() * 31 + to.hashCode();
    }

    @Override
    public String toString() {
        return "EdgeInfo{" + "from=" + from + ", to=" + to + ", weight=" + weight + '}';
    }
}