package graph;

import static org.junit.Assert.*;

import java.util.Collections;

import org.junit.Test;

/** Runs the GraphInstanceTest tests on ConcreteVerticesGraph, and tests its toString() and Vertex. */
public class ConcreteVerticesGraphTest extends GraphInstanceTest {

    @Override
    public Graph<String> emptyInstance() {
        return new ConcreteVerticesGraph();
    }

    // Testing strategy for ConcreteVerticesGraph.toString()
    //   empty graph; graph with vertices and edges

    @Test
    public void testToString() {
        Graph<String> graph = emptyInstance();
        assertEquals("[]", graph.toString());
        graph.set("b", "a", 3);
        graph.add("c");
        assertEquals("[b -> {a=3}, a -> {}, c -> {}]", graph.toString());
    }

    // Testing strategy for Vertex
    //   constructor: valid label, null label
    //   setTarget: weight < 0, = 0, > 0; edge exists, does not exist
    //   getLabel(), getTargets(), toString(): 0, 1 targets; changing the returned map

    @Test
    public void testVertexSetTarget() {
        Vertex vertex = new Vertex("a");
        assertEquals("a", vertex.getLabel());
        assertEquals("a -> {}", vertex.toString());
        assertEquals(0, vertex.setTarget("b", 0));
        assertEquals(0, vertex.setTarget("b", 2));
        assertEquals(2, vertex.setTarget("b", 6));
        assertEquals("a -> {b=6}", vertex.toString());
        assertEquals(6, vertex.setTarget("b", 0));
        assertEquals(Collections.emptyMap(), vertex.getTargets());
    }

    @Test
    public void testVertexNoRepExposure() {
        Vertex vertex = new Vertex("a");
        vertex.getTargets().put("b", 1);
        assertEquals(Collections.emptyMap(), vertex.getTargets());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testVertexNullLabel() {
        new Vertex(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testVertexNegativeWeight() {
        new Vertex("a").setTarget("b", -1);
    }
}
