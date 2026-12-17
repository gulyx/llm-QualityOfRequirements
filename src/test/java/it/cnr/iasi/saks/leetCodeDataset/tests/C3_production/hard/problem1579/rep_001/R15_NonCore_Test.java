package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1579.rep_001;

import org.junit.Test;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;
import static org.junit.Assert.*;

public class R15_NonCore_Test {

    @Test
    void testHappyPath() {
        int n = 3;
        int[][] edges = {
            {3, 1, 2},
            {3, 1, 3},
            {3, 2, 3}
        };
        Solution subject = new Solution();
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    void testAliceConnectedButNotBob() {
        int n = 2;
        int[][] edges = {
            {1, 1, 2}
        };
        Solution subject = new Solution();
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(-1, result);
    }

    @Test
    void testOnlyType1And2Edges() {
        int n = 2;
        int[][] edges = {
            {1, 1, 2},
            {2, 1, 2}
        };
        Solution subject = new Solution();
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(0, result);
    }

    @Test
    void testSingleNode() {
        int n = 1;
        int[][] edges = {
            {3, 1, 1},
            {3, 1, 1}
        };
        Solution subject = new Solution();
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(2, result);
    }

    @Test
    void testRedundantEdges() {
        int n = 3;
        int[][] edges = {
            {3, 1, 2},
            {3, 1, 3},
            {3, 2, 3}
        };
        Solution subject = new Solution();
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    void testBobNotConnected() {
        int n = 3;
        int[][] edges = {
            {3, 1, 2},
            {1, 1, 3}
        };
        Solution subject = new Solution();
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(-1, result);
    }

    @Test
    void testAllType1And2Edges() {
        int n = 3;
        int[][] edges = {
            {1, 1, 2},
            {1, 2, 3},
            {2, 1, 3},
            {2, 2, 3}
        };
        Solution subject = new Solution();
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(0, result);
    }

    @Test
    void testRedundantForAliceOnly() {
        int n = 3;
        int[][] edges = {
            {3, 1, 2},
            {3, 1, 3},
            {1, 2, 3}
        };
        Solution subject = new Solution();
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    void testAliceNotConnected() {
        int n = 3;
        int[][] edges = {
            {3, 1, 2},
            {2, 2, 3}
        };
        Solution subject = new Solution();
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(-1, result);
    }

    @Test
    void testCycleEdges() {
        int n = 4;
        int[][] edges = {
            {3, 1, 2},
            {3, 1, 3},
            {3, 1, 4},
            {3, 2, 3}
        };
        Solution subject = new Solution();
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }
}
