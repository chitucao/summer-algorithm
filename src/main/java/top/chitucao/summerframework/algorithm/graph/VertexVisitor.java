package top.chitucao.summerframework.algorithm.graph;

/**
 * VertexVisitor
 *
 * @author chitucao(zhonggang.zhu)
 * @version Id: VertexVisitor.java, v 0.1 2025-04-18 15:06 chitucao Exp $$
 */
public interface VertexVisitor<V> {

    boolean visit(V v);

}