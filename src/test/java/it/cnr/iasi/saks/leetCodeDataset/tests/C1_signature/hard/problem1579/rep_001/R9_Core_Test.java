package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1579.rep_001;

import org.junit.jupiter.api.Test;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class R9_Core_Test {

    @Test
    public void testHappyPath() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 0, 1}, {3, 1, 2}, {3, 0, 2}};
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testMinimalConnected() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{3, 0, 1}};
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testTwoEdgesForAliceAndBob() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{1, 0, 1}, {2, 0, 1}};
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testRedundantEdges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 0, 1}, {3, 1, 2}, {1, 0, 2}};
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testAliceConnectedBobNot() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{1, 0, 1}};
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testBothDisconnected() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {{3, 0, 1}, {3, 2, 3}};
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testMultipleRedundantEdges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 0, 1}, {3, 1, 2}, {3, 0, 2}, {1, 0, 1}, {2, 1, 2}};
        assertEquals(3, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testInsufficientEdgesForAlice() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{2, 0, 1}, {2, 1, 2}};
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testSingleNodeWithEdges() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {{3, 0, 0}};
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testComponentsConnectedViaDifferentTypes() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {{3, 0, 1}, {3, 2, 3}, {1, 1, 2}};
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }
}
