package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1579.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class R38_Core_Test {

    @Test
    public void testThreeNodesThreeTypeThreeEdges() {
        int n = 3;
        int[][] edges = {
            {3, 0, 1},
            {3, 1, 2},
            {3, 0, 2}
        };
        Solution subject = new Solution();
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    public void testTwoNodesOnlyTypeTwoEdge() {
        int n = 2;
        int[][] edges = {{2, 0, 1}};
        Solution subject = new Solution();
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(-1, result);
    }

    @Test
    public void testTwoNodesOnlyTypeOneEdge() {
        int n = 2;
        int[][] edges = {{1, 0, 1}};
        Solution subject = new Solution();
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(-1, result);
    }

    @Test
    public void testSingleNodeNoEdges() {
        int n = 1;
        int[][] edges = {};
        Solution subject = new Solution();
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(0, result);
    }

    @Test
    public void testTwoNodesTwoTypeThreeEdges() {
        int n = 2;
        int[][] edges = {
            {3, 0, 1},
            {3, 0, 1}
        };
        Solution subject = new Solution();
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    public void testSingleNodeMultipleEdges() {
        int n = 1;
        int[][] edges = {
            {3, 0, 1},
            {3, 0, 1},
            {1, 0, 1}
        };
        Solution subject = new Solution();
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(3, result);
    }

    @Test
    public void testRedundantTypeOneEdge() {
        int n = 3;
        int[][] edges = {
            {3, 0, 1},
            {3, 1, 2},
            {1, 0, 2}
        };
        Solution subject = new Solution();
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    public void testRedundantTypeTwoEdge() {
        int n = 3;
        int[][] edges = {
            {3, 0, 1},
            {3, 1, 2},
            {2, 0, 2}
        };
        Solution subject = new Solution();
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    public void testFourNodesWithRedundantEdges() {
        int n = 4;
        int[][] edges = {
            {3, 0, 1},
            {3, 1, 2},
            {3, 2, 3},
            {3, 0, 2}
        };
        Solution subject = new Solution();
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(2, result);
    }

    @Test
    public void testMinimallyConnectedGraph() {
        int n = 3;
        int[][] edges = {
            {3, 0, 1},
            {3, 1, 2}
        };
        Solution subject = new Solution();
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(0, result);
    }
}
