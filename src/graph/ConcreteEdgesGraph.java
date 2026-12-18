package graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/** A Graph with String labels, stored as a set of vertices and a list of edges. */
public class ConcreteEdgesGraph implements Graph<String> {

    private final Set<String> vertices = new HashSet<>();
    private final List<Edge> edges = new ArrayList<>();

    // Abstraction function:
    //   AF(vertices, edges) = the directed graph whose vertices are the labels in vertices
    //     and that has an edge e.source -> e.target with weight e.weight for every e in edges
    // Representation invariant:
    //   vertices and edges are not null
    //   source and target of every edge are in vertices
    //   every edge has weight > 0
    //   at most one edge for each (source, target) pair
    // Safety from rep exposure:
    //   fields are private and final, String and Edge are immutable
    //   vertices() returns an unmodifiable copy, sources() and targets() return new maps

    /** Makes an empty graph. */
    public ConcreteEdgesGraph() {
        checkRep();
    }

    private void checkRep() {
        assert vertices != null;
        assert edges != null;
        Set<List<String>> pairs = new HashSet<>();
        for (Edge edge : edges) {
            assert vertices.contains(edge.getSource());
            assert vertices.contains(edge.getTarget());
            assert edge.getWeight() > 0;
            List<String> pair = new ArrayList<>();
            pair.add(edge.getSource());
            pair.add(edge.getTarget());
            assert pairs.add(pair) : "two edges for " + pair;
        }
    }

    @Override
    public boolean add(String vertex) {
        boolean added = vertices.add(vertex);
        checkRep();
        return added;
    }

    @Override
    public int set(String source, String target, int weight) {
        Edge newEdge = new Edge(source, target, weight); // also checks the arguments
        int previous = 0;
        for (int i = 0; i < edges.size(); i++) {
            Edge edge = edges.get(i);
            if (edge.getSource().equals(source) && edge.getTarget().equals(target)) {
                previous = edge.getWeight();
                edges.remove(i); // Edge is immutable so we cant just change the weight
                break;
            }
        }
        if (weight > 0) {
            vertices.add(source);
            vertices.add(target);
            edges.add(newEdge);
        }
        checkRep();
        return previous;
    }

    @Override
    public boolean remove(String vertex) {
        boolean removed = vertices.remove(vertex);
        edges.removeIf(edge -> edge.getSource().equals(vertex) || edge.getTarget().equals(vertex));
        checkRep();
        return removed;
    }

    @Override
    public Set<String> vertices() {
        return Collections.unmodifiableSet(new HashSet<>(vertices));
    }

    @Override
    public Map<String, Integer> sources(String target) {
        Map<String, Integer> sources = new HashMap<>();
        for (Edge edge : edges) {
            if (edge.getTarget().equals(target)) {
                sources.put(edge.getSource(), edge.getWeight());
            }
        }
        return sources;
    }

    @Override
    public Map<String, Integer> targets(String source) {
        Map<String, Integer> targets = new HashMap<>();
        for (Edge edge : edges) {
            if (edge.getSource().equals(source)) {
                targets.put(edge.getTarget(), edge.getWeight());
            }
        }
        return targets;
    }

    /**
     * @return "vertices: [a, b], edges: [a -> b (3)]" with the vertices in alphabetical
     *         order and the edges in the order they were last set
     */
    @Override
    public String toString() {
        return "vertices: " + new TreeSet<>(vertices) + ", edges: " + edges;
    }
}

/**
 * An immutable directed edge with a weight.
 * This class is internal to the rep of ConcreteEdgesGraph.
 */
class Edge {

    private final String source;
    private final String target;
    private final int weight;

    // Abstraction function:
    //   AF(source, target, weight) = the edge from source to target with that weight
    // Representation invariant:
    //   source != null, target != null, weight >= 0
    // Safety from rep exposure:
    //   all fields are private, final and of immutable types

    /**
     * @param source label of the source vertex, not null
     * @param target label of the target vertex, not null
     * @param weight weight of the edge, at least 0
     * @throws IllegalArgumentException if source or target is null or weight is negative
     */
    public Edge(String source, String target, int weight) {
        if (source == null || target == null) {
            throw new IllegalArgumentException("source and target must not be null");
        }
        if (weight < 0) {
            throw new IllegalArgumentException("weight must not be negative: " + weight);
        }
        this.source = source;
        this.target = target;
        this.weight = weight;
        checkRep();
    }

    private void checkRep() {
        assert source != null;
        assert target != null;
        assert weight >= 0;
    }

    /** @return the label of the source vertex */
    public String getSource() {
        return source;
    }

    /** @return the label of the target vertex */
    public String getTarget() {
        return target;
    }

    /** @return the weight of this edge */
    public int getWeight() {
        return weight;
    }

    /** @return this edge as "source -> target (weight)" */
    @Override
    public String toString() {
        return source + " -> " + target + " (" + weight + ")";
    }
}
