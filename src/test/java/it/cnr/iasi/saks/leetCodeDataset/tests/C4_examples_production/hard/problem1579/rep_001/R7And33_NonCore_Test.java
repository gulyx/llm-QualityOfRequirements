package it.cnr.iasi.saks.leetCodeDataset.tests.C4_examples_production.hard.problem1579.rep_001;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;

public class R7And33_NonCore_Test {

    @Test
    void testExample1() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
            {3,1,2},
            {3,2,3},
            {1,1,3},
            {1,2,4},
            {1,1,2},
            {2,3,4}
        };
        int expected = 2;
        assertEquals(expected, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testExample2() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
            {3,1,2},
            {3,2,3},
            {1,1,4},
            {2,1,4}
        };
        int expected = 0;
        assertEquals(expected, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testExample3() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
            {3,2,3},
            {1,1,2},
            {2,3,4}
        };
        int expected = -1;
        assertEquals(expected, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testSingleNode() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {
            {1,1,1},
            {2,1,1},
            {3,1,1}
        };
        int expected = 3;
        assertEquals(expected, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testNoRedundantEdges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3,1,2},
            {3,2,3}
        };
        int expected = 0;
        assertEquals(expected, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testRedundantEdges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3,1,2},
            {3,1,3},
            {3,2,3}
        };
        int expected = 1;
        assertEquals(expected, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testEdgesNeededForOne() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3,1,2},
            {1,2,3},
            {2,2,3}
        };
        int expected = 0;
        assertEquals(expected, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testMultipleRedundantEdges() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
            {3,1,2},
            {3,1,3},
            {3,1,4},
            {3,2,3},
            {3,2,4},
            {3,3,4}
        };
        int expected = 3;
        assertEquals(expected, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testAliceDisconnected() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{1,1,2}};
        int expected = -1;
        assertEquals(expected, subject.maxNumEdgesToRemove(n, edges));
    }

    @Test
    void testBobDisconnected() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{2,1,2}};
        int expected = -1;
        assertEquals(expected, subject.maxNumEdgesToRemove(n, edges));
    }
}
