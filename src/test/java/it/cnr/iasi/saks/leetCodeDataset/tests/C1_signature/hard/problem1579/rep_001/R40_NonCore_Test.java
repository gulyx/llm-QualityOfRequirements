package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1579.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class R40_NonCore_Test {

    @Test
    void testHappyPathSimpleGraph() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 0, 1}, {3, 1, 2}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    void testSeparateRedundantEdgesForAliceAndBob() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{1, 0, 1}, {2, 0, 1}, {1, 1, 2}, {2, 1, 2}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(2, result);
    }

    @Test
    void testDisconnectedGraph() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {{3, 0, 1}, {1, 2, 3}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(-1000, result);
    }

    @Test
    void testBobCannotTraverse() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{1, 0, 1}, {1, 1, 2}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(-1000, result);
    }

    @Test
    void testSingleNode() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(0, result);
    }

    @Test
    void testMultipleType3EdgesCycle() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 0, 1}, {3, 1, 2}, {3, 0, 2}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    void testType3AndType1EdgeSameNodes() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{3, 0, 1}, {1, 0, 1}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    void testNecessaryEdgesForBoth() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{1, 0, 1}, {2, 1, 2}, {3, 0, 2}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(0, result);
    }

    @Test
    void testMixedEdgesWithRedundancy() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {{3, 0, 1}, {3, 1, 2}, {1, 2, 3}, {2, 0, 3}, {3, 0, 2}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(2, result);
    }

    @Test
    void testNoRedundantEdges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{3, 0, 1}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(0, result);
    }
}
