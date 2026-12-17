package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1579.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class R8_Core_Test {

    @Test
    void testTwoNodesOneTypeThreeEdge() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{3, 1, 2}};
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testThreeNodesRedundantTypeThreeEdges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 1, 2}, {3, 2, 3}, {3, 1, 3}};
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testTwoNodesTypeOneAndTypeTwoEdges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{1, 1, 2}, {2, 1, 2}};
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testAliceNotConnected() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{1, 1, 2}};
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testBobNotConnected() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{2, 1, 2}};
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testBothNotConnected() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{1, 1, 2}, {2, 2, 3}};
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testSingleNode() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {};
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testThreeNodesCycleTypeThreeEdges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 1, 2}, {3, 2, 3}, {3, 1, 3}};
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testTypeThreeAndTypeOneTwoEdges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 1, 2}, {1, 2, 3}, {2, 1, 3}};
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testFourNodesWithMultipleEdges() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {{3, 1, 2}, {3, 3, 4}, {1, 1, 3}, {2, 2, 4}};
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }
}
