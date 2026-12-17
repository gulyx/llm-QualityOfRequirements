package it.cnr.iasi.saks.leetCodeDataset.tests.C4_examples_production.hard.problem1579.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class R14_Core_Test {

    @Test
    void testHappyPathExample1() {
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
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(2, result);
    }

    @Test
    void testOutputZeroExample2() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
            {3, 1, 2},
            {3, 2, 3},
            {1, 1, 4},
            {2, 1, 4}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(0, result);
    }

    @Test
    void testNotFullyTraversableExample3() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
            {3, 2, 3},
            {1, 1, 2},
            {2, 3, 4}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(-1, result);
    }

    @Test
    void testSingleNodeNoEdges() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(0, result);
    }

    @Test
    void testTwoNodesSingleType3Edge() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{3, 1, 2}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(0, result);
    }

    @Test
    void testTwoNodesTwoType3Edges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{3, 1, 2}, {3, 1, 2}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    void testTwoNodesType1AndType2Edges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{1, 1, 2}, {2, 1, 2}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(0, result);
    }

    @Test
    void testThreeNodesCycleType3Edges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {{3, 1, 2}, {3, 2, 3}, {3, 1, 3}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    void testAliceOnlyEdgeNotBob() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{1, 1, 2}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(-1, result);
    }

    @Test
    void testBobOnlyEdgeNotAlice() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{2, 1, 2}};
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(-1, result);
    }
}
