package graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** A Graph with String labels, stored as a list of vertices that know their outgoing edges. */
public class ConcreteVerticesGraph implements Graph<String> {

    private final List<Vertex> vertices = new ArrayList<>();

    // Abstraction function:
    //   AF(vertices) = the directed graph with a vertex v.label for every v in vertices and
    //     an edge v.label -> t with weight w for every entry (t, w) in v.targets
    // Representation invariant:
    //   vertices is not null and all labels are different
    //   every target of every vertex is the label of a vertex in vertices
    // Safety from rep exposure:
    //   vertices is private and final, and no Vertex object is ever returned
    //   vertices() returns an unmodifiable copy, sources() and targets() return new maps

    /** Makes an empty graph. */
    public ConcreteVerticesGraph() {
        checkRep();
    }

    private void checkRep() {
        assert vertices != null;
        Set<String> labels = vertices();
        assert labels.size() == vertices.size() : "duplicate labels";
        for (Vertex vertex : vertices) {
            assert labels.containsAll(vertex.getTargets().keySet());
        }
    }

    // returns the vertex with this label, or null if its not in the graph
    private Vertex find(String label) {
        for (Vertex vertex : vertices) {
            if (vertex.getLabel().equals(label)) {
                return vertex;
            }
        }
        return null;
    }

    @Override
    public boolean add(String vertex) {
        if (find(vertex) != null) {
            return false;
        }
        vertices.add(new Vertex(vertex));
        checkRep();
        return true;
    }

    @Override
    public int set(String source, String target, int weight) {
        if (source == null || target == null || weight < 0) {
            throw new IllegalArgumentException("null vertex or negative weight");
        }
        if (weight > 0) {
            add(source);
            add(target);
        }
        Vertex from = find(source);
        // from is null only when weight is 0 and source dosent exist
        int previous = from == null ? 0 : from.setTarget(target, weight);
        checkRep();
        return previous;
    }

    @Override
    public boolean remove(String vertex) {
        Vertex found = find(vertex);
        if (found == null) {
            return false;
        }
        vertices.remove(found);
        for (Vertex other : vertices) {
            other.setTarget(vertex, 0); // incoming edges
        }
        checkRep();
        return true;
    }

    @Override
    public Set<String> vertices() {
        Set<String> labels = new HashSet<>();
        for (Vertex vertex : vertices) {
            labels.add(vertex.getLabel());
        }
        return Collections.unmodifiableSet(labels);
    }

    @Override
    public Map<String, Integer> sources(String target) {
        Map<String, Integer> sources = new HashMap<>();
        for (Vertex vertex : vertices) {
            Integer weight = vertex.getTargets().get(target);
            if (weight != null) {
                sources.put(vertex.getLabel(), weight);
            }
        }
        return sources;
    }

    @Override
    public Map<String, Integer> targets(String source) {
        Vertex vertex = find(source);
        return vertex == null ? new HashMap<>() : vertex.getTargets();
    }

    /**
     * @return "[a -> {b=3}, b -> {}]", every vertex with its targets and weights,
     *         in the order the vertices were added
     */
    @Override
    public String toString() {
        return vertices.toString();
    }
}

/**
 * A mutable vertex: a label that never changes, and the weighted edges going out of it.
 * This class is internal to the rep of ConcreteVerticesGraph.
 */
class Vertex {

    private final String label;
    private final Map<String, Integer> targets = new LinkedHashMap<>();

    // Abstraction function:
    //   AF(label, targets) = the vertex called label with an edge to t of weight
    //     targets.get(t) for every key t in targets
    // Representation invariant:
    //   label != null, no key in targets is null, every weight in targets is > 0
    // Safety from rep exposure:
    //   fields are private and final, label is an immutable String
    //   getTargets() returns a copy of the map

    /**
     * Makes a vertex with no outgoing edges.
     *
     * @param label label of the vertex, not null
     * @throws IllegalArgumentException if label is null
     */
    public Vertex(String label) {
        if (label == null) {
            throw new IllegalArgumentException("label must not be null");
        }
        this.label = label;
        checkRep();
    }

    private void checkRep() {
        assert label != null;
        for (Map.Entry<String, Integer> entry : targets.entrySet()) {
            assert entry.getKey() != null;
            assert entry.getValue() > 0;
        }
    }

    /** @return the label of this vertex */
    public String getLabel() {
        return label;
    }

    /** @return a new map from each target of this vertex to the weight of the edge */
    public Map<String, Integer> getTargets() {
        return new LinkedHashMap<>(targets);
    }

    /**
     * Adds, updates or (if weight is 0) removes the edge from this vertex to target.
     *
     * @param target label of the target vertex, not null
     * @param weight new weight, at least 0
     * @return the previous weight of the edge, or 0 if there was no edge
     * @throws IllegalArgumentException if target is null or weight is negative
     */
    public int setTarget(String target, int weight) {
        if (target == null || weight < 0) {
            throw new IllegalArgumentException("null target or negative weight");
        }
        Integer previous = weight == 0 ? targets.remove(target) : targets.put(target, weight);
        checkRep();
        return previous == null ? 0 : previous;
    }

    /** @return this vertex as "label -> {target=weight, ...}" */
    @Override
    public String toString() {
        return label + " -> " + targets;
    }
}
