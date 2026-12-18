package graph;

import static org.junit.Assert.*;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;

import org.junit.Test;

/** Tests for the instance methods of Graph, run once for every implementation. */
public abstract class GraphInstanceTest {

    // Testing strategy
    //   add(vertex):    vertex is new, already in the graph
    //   set(s, t, w):   w = 0, w > 0
    //                   edge exists, does not exist
    //                   vertices exist, do not exist; s = t, s != t
    //   remove(vertex): in the graph, not in the graph
    //                   has no edges, incoming edges, outgoing edges
    //   vertices():     0, 1, > 1 vertices
    //   sources(t), targets(s): 0, 1, > 1 edges; label not in the graph; edge direction

    /** @return a new empty graph of the implementation being tested */
    public abstract Graph<String> emptyInstance();

    @Test(expected = AssertionError.class)
    public void testAssertionsEnabled() {
        assert false; // needs VM argument -ea
    }

    @Test
    public void testInitialVerticesEmpty() {
        assertEquals(Collections.emptySet(), emptyInstance().vertices());
    }

    @Test
    public void testAddNewAndDuplicate() {
        Graph<String> graph = emptyInstance();
        assertTrue(graph.add("a"));
        assertEquals(Collections.singleton("a"), graph.vertices());
        assertFalse(graph.add("a"));
        assertTrue(graph.add("b"));
        assertEquals(new HashSet<>(Arrays.asList("a", "b")), graph.vertices());
    }

    @Test
    public void testSetNewEdgeAddsVertices() {
        Graph<String> graph = emptyInstance();
        assertEquals(0, graph.set("a", "b", 5));
        assertEquals(new HashSet<>(Arrays.asList("a", "b")), graph.vertices());
        assertEquals(Collections.singletonMap("b", 5), graph.targets("a"));
        assertEquals(Collections.singletonMap("a", 5), graph.sources("b"));
    }

    @Test
    public void testSetUpdatesWeight() {
        Graph<String> graph = emptyInstance();
        graph.add("a");
        graph.add("b");
        graph.set("a", "b", 5);
        assertEquals(5, graph.set("a", "b", 7));
        assertEquals(Collections.singletonMap("b", 7), graph.targets("a"));
    }

    @Test
    public void testSetZeroRemovesEdge() {
        Graph<String> graph = emptyInstance();
        graph.set("a", "b", 5);
        assertEquals(5, graph.set("a", "b", 0));
        assertEquals(Collections.emptyMap(), graph.targets("a"));
        assertEquals(new HashSet<>(Arrays.asList("a", "b")), graph.vertices());
    }

    @Test
    public void testSetZeroNoEdge() {
        Graph<String> graph = emptyInstance();
        assertEquals(0, graph.set("a", "b", 0));
        assertEquals(Collections.emptySet(), graph.vertices());
    }

    @Test
    public void testSelfEdge() {
        Graph<String> graph = emptyInstance();
        assertEquals(0, graph.set("a", "a", 2));
        assertEquals(Collections.singletonMap("a", 2), graph.sources("a"));
        assertTrue(graph.remove("a"));
        assertEquals(Collections.emptySet(), graph.vertices());
    }

    @Test
    public void testRemoveVertex() {
        Graph<String> graph = emptyInstance();
        graph.add("a");
        assertFalse(graph.remove("b"));
        assertTrue(graph.remove("a"));
        assertEquals(Collections.emptySet(), graph.vertices());
    }

    @Test
    public void testRemoveVertexWithEdges() {
        Graph<String> graph = emptyInstance();
        graph.set("a", "b", 1);
        graph.set("b", "c", 2);
        graph.set("a", "c", 3);
        assertTrue(graph.remove("b"));
        assertEquals(new HashSet<>(Arrays.asList("a", "c")), graph.vertices());
        assertEquals(Collections.singletonMap("c", 3), graph.targets("a"));
        assertEquals(Collections.singletonMap("a", 3), graph.sources("c"));
    }

    @Test
    public void testSourcesAndTargetsMany() {
        Graph<String> graph = emptyInstance();
        graph.set("a", "c", 1);
        graph.set("b", "c", 2);
        graph.set("a", "b", 4);
        assertEquals(new HashSet<>(Arrays.asList("a", "b")), graph.sources("c").keySet());
        assertEquals(Integer.valueOf(2), graph.sources("c").get("b"));
        assertEquals(new HashSet<>(Arrays.asList("b", "c")), graph.targets("a").keySet());
        assertEquals(Collections.emptyMap(), graph.targets("c"));
        assertEquals(Collections.emptyMap(), graph.sources("z"));
    }
}
