package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1579.rep_001;

import org.junit.jupiter.api.Test;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;
import static org.junit.jupiter.api.Assertions.*;

public class R17_NonCore_Test {

    @Test
    public void testHappyPath() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 1, 2}, {3, 2, 3}, {3, 1, 3}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    public void testOnlyType3Edges() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {{3, 1, 2}, {3, 1, 3}, {3, 1, 4}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(0, result);
    }

    @Test
    public void testOnlyType1AndType2Edges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{1, 1, 2}, {2, 1, 2}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(0, result);
    }

    @Test
    public void testDisconnectedAliceGraph() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{1, 1, 2}, {1, 2, 3}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(-1, result);
    }

    @Test
    public void testDisconnectedBobGraph() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{2, 1, 2}, {2, 2, 3}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(-1, result);
    }

    @Test
    public void testType3EdgeNotNeeded() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 1, 2}, {3, 1, 3}, {3, 2, 3}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    public void testMixedEdges() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {{3, 1, 2}, {1, 2, 3}, {2, 3, 4}, {3, 1, 4}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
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
    public void testMultipleType3EdgesRequired() {
        Solution subject = new Solution();
        int n = 5;
        int[][] edges = {{3, 1, 2}, {3, 2, 3}, {3, 3, 4}, {3, 4, 5}, {1, 1, 5}, {2, 1, 5}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(2, result);
    }

    @Test
    public void testAllEdgesType1And2() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {{1, 1, 2}, {1, 2, 3}, {2, 1, 4}, {2, 4, 3}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(0, result);
    }
}
