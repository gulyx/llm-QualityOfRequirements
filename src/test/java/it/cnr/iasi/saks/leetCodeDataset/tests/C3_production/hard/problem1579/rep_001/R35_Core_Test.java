package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1579.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class R35_Core_Test {

    @Test
    void testHappyPath() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{3, 1, 2}};
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testRedundantType3Edges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 1, 2}, {3, 2, 3}, {3, 1, 3}};
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testMixedEdgesAllNeeded() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 1, 2}, {3, 2, 3}, {1, 1, 3}, {2, 1, 3}};
        assertEquals(2, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testDisconnectedGraph() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 1, 2}};
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testAliceConnectedBobNot() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{1, 1, 2}};
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testBobConnectedAliceNot() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{2, 1, 2}};
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testSingleNodeNoEdges() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {};
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testSingleNodeWithEdge() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {{3, 1, 1}};
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testEdgesNeededForBoth() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 1, 2}, {1, 2, 3}, {2, 1, 3}};
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testRedundantInLargerGraph() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {{3, 1, 2}, {3, 2, 3}, {3, 3, 4}, {3, 1, 4}};
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }
}
