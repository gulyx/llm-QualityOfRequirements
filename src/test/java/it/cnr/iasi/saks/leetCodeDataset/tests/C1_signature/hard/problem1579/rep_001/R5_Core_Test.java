package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1579.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class R5_Core_Test {

    @Test
    public void testSingleNodeNoEdges() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {};
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testSingleNodeWithRedundantEdge() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {{3, 0, 0}};
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testTwoNodesMinEdges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{3, 0, 1}};
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testTwoNodesRedundantEdges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{3, 0, 1}, {3, 0, 1}};
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testThreeNodesFullyConnected() {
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
    public void testAliceNotConnected() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {1, 0, 1},
            {3, 1, 2}
        };
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testBobNotConnected() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {2, 0, 1},
            {3, 1, 2}
        };
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testRedundantType3Edges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3, 0, 1},
            {3, 0, 2},
            {3, 1, 2},
            {3, 0, 1}
        };
        assertEquals(2, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testMixedEdgeTypes() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {1, 0, 1},
            {2, 0, 2},
            {3, 1, 2}
        };
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testOverlappingRedundantEdges() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
            {3, 0, 1},
            {3, 0, 2},
            {3, 0, 3},
            {3, 1, 2},
            {3, 1, 3},
            {3, 2, 3}
        };
        assertEquals(3, subject.maxNumEdgesToRemove(n, edges));
    }
}
