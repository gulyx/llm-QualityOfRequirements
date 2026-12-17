package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1579.rep_001;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;

public class R38_Core_Test {

    @Test
    public void testHappyPathWithRedundantEdges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3,1,2},
            {3,1,3},
            {3,2,3}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        Assertions.assertEquals(1, result);
    }

    @Test
    public void testMinimalConnectedGraph() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = { {3,1,2} };
        int result = subject.maxNumEdgesToRemove(n, edges);
        Assertions.assertEquals(0, result);
    }

    @Test
    public void testAliceAndBobWithSeparateEdges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {1,1,2},
            {2,1,2}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        Assertions.assertEquals(0, result);
    }

    @Test
    public void testAliceConnectedButBobNot() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {1,1,2},
            {1,2,3}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        Assertions.assertEquals(-1, result);
    }

    @Test
    public void testSingleNodeWithMultipleEdges() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {
            {3,1,1},
            {3,1,1},
            {3,1,1}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        Assertions.assertEquals(3, result);
    }

    @Test
    public void testAliceNotConnectedBobConnected() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {1,1,2},
            {1,2,3},
            {3,1,3}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        Assertions.assertEquals(-1, result);
    }

    @Test
    public void testBobNotConnectedAliceConnected() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {2,1,2},
            {2,2,3},
            {3,1,3}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        Assertions.assertEquals(-1, result);
    }

    @Test
    public void testRedundantEdgesForBoth() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
            {3,1,2},
            {3,1,3},
            {3,1,4},
            {3,2,3}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        Assertions.assertEquals(1, result);
    }

    @Test
    public void testMixedEdgesAllNecessary() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3,1,2},
            {1,2,3},
            {2,1,3}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        Assertions.assertEquals(0, result);
    }

    @Test
    public void testRedundantForBobOnly() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
            {3,1,2},
            {3,1,3},
            {3,1,4},
            {2,2,3}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        Assertions.assertEquals(1, result);
    }
}
