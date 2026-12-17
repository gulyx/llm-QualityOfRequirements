package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1579.rep_001;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class R5_NonCore_Test {

    @Test
    public void testHappyPath() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3, 0, 1},
            {3, 1, 2},
            {3, 0, 2}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    public void testNotConnectedAlice() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{1, 0, 1}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(-1, result);
    }

    @Test
    public void testNotConnectedBob() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{2, 0, 1}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(-1, result);
    }

    @Test
    public void testSingleNode() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(0, result);
    }

    @Test
    public void testTwoNodesOneEdge() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{3, 0, 1}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(0, result);
    }

    @Test
    public void testTwoNodesTwoEdges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {3, 0, 1},
            {3, 0, 1}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    public void testMixedEdges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3, 0, 1},
            {1, 0, 2},
            {2, 1, 2}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(0, result);
    }

    @Test
    public void testRedundantEdges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3, 0, 1},
            {3, 1, 2},
            {3, 0, 2}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    public void testAliceNotConnected() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {1, 0, 1},
            {1, 0, 2}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(-1, result);
    }

    @Test
    public void testBobNotConnected() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {2, 0, 1},
            {2, 0, 2}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(-1, result);
    }
}
