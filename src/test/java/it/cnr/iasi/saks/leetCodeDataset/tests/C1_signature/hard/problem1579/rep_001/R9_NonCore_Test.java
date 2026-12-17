package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1579.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class R9_NonCore_Test {

    @Test
    void testHappyPath() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 0, 1}, {3, 1, 2}, {3, 0, 2}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    void testMinimumEdgesRequired() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{3, 0, 1}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(0, result);
    }

    @Test
    void testRedundantEdges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{3, 0, 1}, {3, 0, 1}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    void testAliceConnectedBobNot() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{1, 0, 1}, {3, 1, 2}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(-1, result);
    }

    @Test
    void testExactlySpanningTree() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 0, 1}, {3, 1, 2}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(0, result);
    }

    @Test
    void testMultipleEdgesForSpanningTree() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {{3, 0, 1}, {3, 1, 2}, {3, 2, 3}, {3, 0, 2}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    void testSingleNode() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {{1, 0, 0}, {2, 0, 0}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(2, result);
    }

    @Test
    void testMixedEdgeTypes() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {{1, 0, 1}, {2, 0, 1}, {3, 1, 2}, {3, 2, 3}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    void testBobDisconnected() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 0, 1}, {1, 1, 2}, {2, 0, 2}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(-1, result);
    }

    @Test
    void testMixedType3AndType2Edges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 0, 1}, {3, 1, 2}, {2, 0, 2}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }
}
