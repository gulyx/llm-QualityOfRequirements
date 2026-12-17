package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1579.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class Original_Test {

    @Test
    public void testHappyPath() {
        Solution subject = new Solution();
        int[][] edges = {{3, 0, 1}, {3, 1, 2}, {3, 0, 2}};
        int result = subject.maxNumEdgesToRemove(3, edges);
        assertEquals(1, result);
    }

    @Test
    public void testMinimalEdges() {
        Solution subject = new Solution();
        int[][] edges = {{3, 0, 1}};
        int result = subject.maxNumEdgesToRemove(2, edges);
        assertEquals(0, result);
    }

    @Test
    public void testAliceAndBobSeparateEdges() {
        Solution subject = new Solution();
        int[][] edges = {{1, 0, 1}, {2, 0, 1}};
        int result = subject.maxNumEdgesToRemove(2, edges);
        assertEquals(0, result);
    }

    @Test
    public void testAliceConnectedButBobNot() {
        Solution subject = new Solution();
        int[][] edges = {{1, 0, 1}, {1, 1, 2}, {2, 0, 2}};
        int result = subject.maxNumEdgesToRemove(3, edges);
        assertEquals(-1, result);
    }

    @Test
    public void testFourNodesCycle() {
        Solution subject = new Solution();
        int[][] edges = {{3, 0, 1}, {3, 1, 2}, {3, 2, 3}, {3, 0, 3}};
        int result = subject.maxNumEdgesToRemove(4, edges);
        assertEquals(1, result);
    }

    @Test
    public void testSingleNode() {
        Solution subject = new Solution();
        int[][] edges = {{3, 0, 0}, {1, 0, 0}, {2, 0, 0}};
        int result = subject.maxNumEdgesToRemove(1, edges);
        assertEquals(3, result);
    }

    @Test
    public void testNoEdges() {
        Solution subject = new Solution();
        int[][] edges = {};
        int result = subject.maxNumEdgesToRemove(2, edges);
        assertEquals(-1, result);
    }

    @Test
    public void testMultipleEdgesSameNodes() {
        Solution subject = new Solution();
        int[][] edges = {{3, 0, 1}, {1, 0, 1}, {2, 0, 1}};
        int result = subject.maxNumEdgesToRemove(2, edges);
        assertEquals(2, result);
    }

    @Test
    public void testNoSharedEdges() {
        Solution subject = new Solution();
        int[][] edges = {{1, 0, 1}, {1, 1, 2}, {2, 0, 2}, {2, 0, 1}};
        int result = subject.maxNumEdgesToRemove(3, edges);
        assertEquals(0, result);
    }

    @Test
    public void testMultipleRedundantEdges() {
        Solution subject = new Solution();
        int[][] edges = {{3, 0, 1}, {1, 0, 1}, {2, 0, 1}};
        int result = subject.maxNumEdgesToRemove(2, edges);
        assertEquals(2, result);
    }
}
