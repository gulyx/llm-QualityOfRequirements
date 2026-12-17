package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1579.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class R12_Core_Test {

    @Test
    public void testHappyPath() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3, 0, 1},
            {3, 1, 2},
            {3, 0, 2}
        };
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testSingleNode() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {};
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testAliceOnlyEdge() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {1, 0, 1}
        };
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testBobOnlyEdge() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {2, 0, 1}
        };
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testMixedEdges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {1, 0, 1},
            {2, 0, 2},
            {3, 1, 2}
        };
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testCycleOfType3() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
            {3, 0, 1},
            {3, 1, 2},
            {3, 2, 3},
            {3, 3, 0}
        };
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testMinEdgesForSpanningTree() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3, 0, 1},
            {3, 1, 2}
        };
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testMultipleType3Edges() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
            {3, 0, 1},
            {3, 1, 2},
            {3, 2, 3},
            {3, 0, 3}
        };
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testAliceOnlyGraph() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {1, 0, 1},
            {1, 1, 2}
        };
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testBridgeEdge() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
            {3, 0, 1},
            {3, 1, 2},
            {3, 2, 3},
            {3, 0, 3}
        };
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }
}
