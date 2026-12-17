package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1579.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class R12_NonCore_Test {

    @Test
    public void testHappyPathRedundantType3Edges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3, 0, 1},
            {3, 0, 2},
            {3, 1, 2}
        };
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testTwoType3EdgesBetweenTwoNodes() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {3, 0, 1},
            {3, 0, 1}
        };
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testSingleNodeWithEdge() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {
            {3, 0, 0}
        };
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testSeparateEdgesForAliceAndBob() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {1, 0, 1},
            {1, 0, 1},
            {2, 0, 1},
            {2, 0, 1}
        };
        assertEquals(2, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testGraphNotFullyTraversable() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {1, 0, 1},
            {2, 1, 2}
        };
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testSingleType3EdgeBetweenTwoNodes() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {3, 0, 1}
        };
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testLinearGraphWithTwoEdges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3, 0, 1},
            {3, 1, 2}
        };
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testDisconnectedGraph() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
            {3, 0, 1},
            {3, 2, 3}
        };
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testRedundantEdgesForAliceAndBob() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {1, 0, 1},
            {2, 0, 1}
        };
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testMixedEdgeTypesWithRedundancy() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3, 0, 1},
            {3, 0, 2},
            {1, 1, 2}
        };
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }
}
