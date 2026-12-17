package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1579.rep_001;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;

public class R2_Core_Test {

    @Test
    void testHappyPath() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 1, 2}, {3, 2, 3}, {3, 1, 3}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    void testSingleNode() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {{3, 1, 1}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    void testTwoNodesOneEdge() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{3, 1, 2}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(0, result);
    }

    @Test
    void testAliceDisconnected() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{1, 1, 2}, {1, 2, 3}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(-1, result);
    }

    @Test
    void testBobDisconnected() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{2, 1, 2}, {2, 2, 3}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(-1, result);
    }

    @Test
    void testRedundantEdges() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {{3, 1, 2}, {3, 1, 3}, {3, 1, 4}, {3, 2, 3}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    void testMixedEdges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 1, 2}, {1, 2, 3}, {2, 1, 3}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(0, result);
    }

    @Test
    void testRedundantForOne() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 1, 2}, {3, 1, 3}, {2, 1, 3}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    void testInsufficientEdges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 1, 2}, {2, 1, 3}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(-1, result);
    }

    @Test
    void testMultipleRedundant() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {{3, 1, 2}, {3, 2, 3}, {3, 3, 4}, {3, 1, 4}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }
}
