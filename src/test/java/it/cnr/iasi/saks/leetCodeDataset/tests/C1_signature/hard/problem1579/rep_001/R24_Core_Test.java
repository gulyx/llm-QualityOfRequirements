package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1579.rep_001;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;

public class R24_Core_Test {

    @Test
    public void testHappyPath() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
            {3, 0, 1},
            {3, 1, 2},
            {3, 2, 3},
            {3, 0, 2}
        };
        int expected = 1;
        assertEquals(expected, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testSingleNodeMultipleEdges() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {
            {3, 0, 0},
            {1, 0, 0}
        };
        int expected = 2;
        assertEquals(expected, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testTwoNodesOneEdge() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {3, 0, 1}
        };
        int expected = 0;
        assertEquals(expected, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testTriangleTypeThreeEdges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3, 0, 1},
            {3, 1, 2},
            {3, 2, 0}
        };
        int expected = 1;
        assertEquals(expected, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testTwoNodesTwoTypeThreeEdges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {3, 0, 1},
            {3, 0, 1}
        };
        int expected = 1;
        assertEquals(expected, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testRedundantAliceEdge() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3, 0, 1},
            {3, 0, 2},
            {1, 0, 1}
        };
        int expected = 1;
        assertEquals(expected, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testAliceGraphDisconnected() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {2, 0, 1}
        };
        int expected = -1;
        assertEquals(expected, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testBobGraphDisconnected() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {1, 0, 1}
        };
        int expected = -1;
        assertEquals(expected, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testRedundantAliceOnlyEdge() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3, 0, 1},
            {3, 0, 2},
            {1, 1, 2}
        };
        int expected = 1;
        assertEquals(expected, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testRedundantBobOnlyEdge() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3, 0, 1},
            {3, 0, 2},
            {2, 1, 2}
        };
        int expected = 1;
        assertEquals(expected, subject.maxNumEdgesToRemove(n, edges));
    }
}
