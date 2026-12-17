package it.cnr.iasi.saks.leetCodeDataset.tests.C4_examples_production.hard.problem1579.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class R16_Core_Test {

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
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(2, result);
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
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(0, result);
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
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(-1, result);
    }

    @Test
    void testSingleNode() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(0, result);
    }

    @Test
    void testSingleType3Edge() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{3, 1, 2}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(0, result);
    }

    @Test
    void testTwoEdgesType1And2() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{1, 1, 2}, {2, 1, 2}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(0, result);
    }

    @Test
    void testTwoRedundantType3Edges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{3, 1, 2}, {3, 1, 2}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    void testAliceNotConnected() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 1, 2}, {2, 1, 3}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(-1, result);
    }

    @Test
    void testRedundantEdgesInAliceAndBob() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3, 1, 2},
            {3, 2, 3},
            {3, 1, 3},
            {1, 1, 3}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(2, result);
    }

    @Test
    void testRedundantForOneButNotTheOther() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3, 1, 2},
            {3, 1, 3},
            {2, 2, 3}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }
}
