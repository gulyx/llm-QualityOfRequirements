package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1579.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class R38_NonCore_Test {

    @Test
    public void testHappyPathWithRedundantEdges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 1, 2}, {3, 1, 3}, {3, 2, 3}};
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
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
    public void testMixedEdges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{3, 1, 2}, {1, 1, 2}, {2, 1, 2}};
        assertEquals(2, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testSingleNodeNoEdges() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {};
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testSingleNodeWithEdges() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {{3, 1, 1}, {2, 1, 1}};
        assertEquals(2, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testMinimalEdgesRequired() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{3, 1, 2}};
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testEdgesRequiredForBoth() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{1, 1, 2}, {2, 1, 2}};
        assertEquals(0, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testDisconnectedForBoth() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {{3, 1, 2}, {3, 3, 4}};
        assertEquals(-1, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testRedundantEdgesForOne() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 1, 2}, {3, 1, 3}, {1, 2, 3}};
        assertEquals(1, subject.maxNumEdgesToRemove(n, edges));
    }
}
