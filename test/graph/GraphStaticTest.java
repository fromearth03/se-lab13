package graph;

import static org.junit.Assert.*;

import java.util.Collections;

import org.junit.Test;

/** Tests for the static method Graph.empty(). */
public class GraphStaticTest {

    // Testing strategy
    //   empty(): no inputs, the only output is an empty graph, observed with vertices()

    @Test(expected = AssertionError.class)
    public void testAssertionsEnabled() {
        assert false; // needs VM argument -ea
    }

    @Test
    public void testEmptyVerticesEmpty() {
        assertEquals(Collections.emptySet(), Graph.empty().vertices());
    }
}
