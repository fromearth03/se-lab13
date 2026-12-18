package graph;

import java.util.Map;
import java.util.Set;

/**
 * A mutable weighted directed graph. Every vertex has a different label (compared
 * with equals) and every edge has a direction and a positive int weight.
 *
 * @param <L> type of the vertex labels, must be immutable
 */
public interface Graph<L> {

    /**
     * Makes an empty graph. Only String labels are supported in this lab.
     *
     * @return a new graph with no vertices and no edges
     */
    public static Graph<String> empty() {
        return new ConcreteEdgesGraph();
    }

    /**
     * Adds a vertex.
     *
     * @param vertex label of the new vertex
     * @return true if the vertex was added, false if it was already in the graph
     *         (then nothing changes)
     */
    public boolean add(L vertex);

    /**
     * Adds, updates or removes the edge from source to target. A nonzero weight adds
     * the edge or changes its weight, and adds missing vertices. A zero weight removes
     * the edge if there is one and changes nothing else.
     *
     * @param source label of the source vertex
     * @param target label of the target vertex
     * @param weight new weight, at least 0
     * @return the previous weight of the edge, or 0 if there was no edge
     */
    public int set(L source, L target, int weight);

    /**
     * Removes a vertex and every edge that starts or ends at it.
     *
     * @param vertex label of the vertex to remove
     * @return true if the vertex was removed, false if it was not in the graph
     *         (then nothing changes)
     */
    public boolean remove(L vertex);

    /** @return the labels of all vertices in the graph */
    public Set<L> vertices();

    /**
     * @param target a label
     * @return a map from each vertex that has an edge to target, to the weight of that edge;
     *         empty if there are none
     */
    public Map<L, Integer> sources(L target);

    /**
     * @param source a label
     * @return a map from each vertex that source has an edge to, to the weight of that edge;
     *         empty if there are none
     */
    public Map<L, Integer> targets(L source);
}
