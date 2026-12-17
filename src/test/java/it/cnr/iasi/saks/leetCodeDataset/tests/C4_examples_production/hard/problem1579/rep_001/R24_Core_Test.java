package it.cnr.iasi.saks.leetCodeDataset.tests.C4_examples_production.hard.problem1579.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class R24_Core_Test {

    @Test
    public void testExample1() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
            {3, 1, 2},
            {3, 2, 3},
            {1, 1, 3},
            {1, 2, 4},
            {1, 1, 2},
            {2, 3, 4}
        };
        int expected = 2;
        assertEquals(expected, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testExample2() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
            {3, 1, 2},
            {3, 2, 3},
            {1, 1, 4},
            {2, 1, 4}
        };
        int expected = 0;
        assertEquals(expected, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testExample3() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
            {3, 2, 3},
            {1, 1, 2},
            {2, 3, 4}
        };
        int expected = -1;
        assertEquals(expected, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testSingleNode() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {};
        int expected = 0;
        assertEquals(expected, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testMinimalEdges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {3, 1, 2}
        };
        int expected = 0;
        assertEquals(expected, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testRedundantType1Edge() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3, 1, 2},
            {3, 2, 3},
            {1, 1, 3}
        };
        int expected = 1;
        assertEquals(expected, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testDisconnectedForBob() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {1, 1, 2},
            {2, 2, 3}
        };
        int expected = -1;
        assertEquals(expected, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testMultipleRedundantEdges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3, 1, 2},
            {3, 1, 3},
            {1, 2, 3},
            {2, 2, 3}
        };
        int expected = 2;
        assertEquals(expected, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testNecessaryForOneRedundantForOther() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3, 1, 2},
            {3, 1, 3},
            {2, 2, 3}
        };
        int expected = 1;
        assertEquals(expected, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    public void testAliceConnectedBobNot() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3, 1, 2},
            {1, 2, 3}
        };
        int expected = -1;
        assertEquals(expected, subject.maxNumEdgesToRemove(n, edges));
    }
}
