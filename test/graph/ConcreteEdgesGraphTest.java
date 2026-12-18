package graph;

import static org.junit.Assert.*;

import org.junit.Test;

/** Runs the GraphInstanceTest tests on ConcreteEdgesGraph, and tests its toString() and Edge. */
public class ConcreteEdgesGraphTest extends GraphInstanceTest {

    @Override
    public Graph<String> emptyInstance() {
        return new ConcreteEdgesGraph();
    }

    // Testing strategy for ConcreteEdgesGraph.toString()
    //   empty graph; graph with vertices and edges

    @Test
    public void testToString() {
        Graph<String> graph = emptyInstance();
        assertEquals("vertices: [], edges: []", graph.toString());
        graph.set("b", "a", 3);
        graph.add("c");
        assertEquals("vertices: [a, b, c], edges: [b -> a (3)]", graph.toString());
    }

    // Testing strategy for Edge
    //   constructor: valid, null source, null target, weight < 0, = 0, > 0
    //   getSource(), getTarget(), getWeight(), toString(): one valid edge

    @Test
    public void testEdgeObservers() {
        Edge edge = new Edge("a", "b", 4);
        assertEquals("a", edge.getSource());
        assertEquals("b", edge.getTarget());
        assertEquals(4, edge.getWeight());
        assertEquals("a -> b (4)", edge.toString());
        assertEquals(0, new Edge("a", "b", 0).getWeight());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEdgeNullSource() {
        new Edge(null, "b", 1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEdgeNullTarget() {
        new Edge("a", null, 1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEdgeNegativeWeight() {
        new Edge("a", "b", -1);
    }
}
