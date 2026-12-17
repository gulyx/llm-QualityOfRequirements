package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1579.rep_001;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;

public class R32_NonCore_Test {

    @Test
    void testSingleNode() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {};
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testMinimalFullyTraversable() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{3, 0, 1}};
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testRedundantType3Edges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{3, 0, 1}, {3, 0, 1}};
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testCycleWithRedundantEdge() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 0, 1}, {3, 1, 2}, {3, 0, 2}};
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testNecessaryType1AndType2Edges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{1, 0, 1}, {2, 0, 1}};
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testNecessaryType1AndType3Edges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{1, 0, 1}, {3, 0, 1}};
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testMultipleRedundantEdges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{1, 0, 1}, {2, 0, 1}, {3, 0, 1}};
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testAliceOnlyConnectivityFailure() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{1, 0, 1}, {1, 1, 2}};
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testBobOnlyConnectivityFailure() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{2, 0, 1}, {2, 1, 2}};
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testMultipleRedundantEdgesInComplexGraph() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
            {3, 0, 1},
            {3, 1, 2},
            {3, 2, 3},
            {3, 0, 2},
            {3, 1, 3}
        };
        assertEquals(2, subject.maxNumEdgesToRemove(n, edges));
    }
}
