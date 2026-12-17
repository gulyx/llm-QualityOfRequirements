package it.cnr.iasi.saks.leetCodeDataset.tests.C4_examples_production.hard.problem1579.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class R5_NonCore_Test {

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
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(expected, result);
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
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(expected, result);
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
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(expected, result);
    }

    @Test
    public void testSingleNode() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {};
        int expected = 0;
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(expected, result);
    }

    @Test
    public void testTwoNodesOneType3() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {{3, 1, 2}};
        int expected = 0;
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(expected, result);
    }

    @Test
    public void testTwoNodesType3AndType1() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {3, 1, 2},
            {1, 1, 2}
        };
        int expected = 1;
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(expected, result);
    }

    @Test
    public void testBobNotConnected() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3, 1, 2},
            {1, 2, 3}
        };
        int expected = -1;
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(expected, result);
    }

    @Test
    public void testThreeNodesRedundantType3() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3, 1, 2},
            {3, 1, 3},
            {3, 2, 3}
        };
        int expected = 1;
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(expected, result);
    }

    @Test
    public void testAliceAndBobSeparateEdges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {1, 1, 2},
            {2, 1, 2}
        };
        int expected = 0;
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(expected, result);
    }

    @Test
    public void testMultipleEdgesIncludingType3() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {3, 1, 2},
            {1, 1, 2},
            {2, 1, 2}
        };
        int expected = 2;
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(expected, result);
    }
}
