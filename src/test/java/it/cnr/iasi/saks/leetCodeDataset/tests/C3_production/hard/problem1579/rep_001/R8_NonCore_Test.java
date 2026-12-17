package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1579.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class R8_NonCore_Test {

    @Test
    public void testHappyPath() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
            {3, 1, 2},
            {3, 2, 3},
            {3, 3, 4},
            {3, 1, 3}
        };
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testMinimalConnectedGraph() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{3, 1, 2}};
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testSingleNode() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {};
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testNotConnectedForAlice() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{2, 1, 2}};
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testNotConnectedForBob() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{1, 1, 2}};
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testMixedEdgeTypes() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3, 1, 2},
            {1, 2, 3},
            {2, 1, 3}
        };
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testRedundantEdgesBetweenSameNodes() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {3, 1, 2},
            {3, 1, 2}
        };
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testEdgeOrderProcessing() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3, 1, 2},
            {3, 2, 3},
            {1, 1, 3},
            {2, 1, 3}
        };
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testSeparatePathsForAliceAndBob() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
            {3, 1, 2},
            {3, 3, 4},
            {1, 1, 3},
            {2, 2, 4}
        };
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testComplexConnectivity() {
        Solution subject = new Solution();
        int n = 5;
        int[][] edges = {
            {3, 1, 2},
            {3, 2, 3},
            {1, 3, 4},
            {2, 3, 5},
            {3, 4, 5}
        };
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }
}
