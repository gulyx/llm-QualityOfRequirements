package it.cnr.iasi.saks.leetCodeDataset.tests.C4_examples_production.hard.problem1579.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1579.Solution;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class R7And33_Core_Test {

    @Test
    public void testExample1() {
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
    public void testExample2() {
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
    public void testExample3() {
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
    public void testAllType3Edges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3,1,2},
            {3,2,3},
            {3,1,3}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    public void testSingleNode() {
        Solution subject = new Solution();
        int n = 1;
        int[][] edges = {
            {3,1,1},
            {3,1,1}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(2, result);
    }

    @Test
    public void testOnlyType1AndType2Edges() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {1,1,2},
            {1,2,3},
            {2,1,2},
            {2,2,3}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(0, result);
    }

    @Test
    public void testRedundantType3Edges() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {3,1,2},
            {3,1,2}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(1, result);
    }

    @Test
    public void testEdgeNeededForOnlyOne() {
        Solution subject = new Solution();
        int n = 3;
        int[][] edges = {
            {3,1,2},
            {1,2,3}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(0, result);
    }

    @Test
    public void testDisconnectedForAlice() {
        Solution subject = new Solution();
        int n = 4;
        int[][] edges = {
            {3,1,2},
            {3,3,4},
            {2,1,3},
            {2,2,4}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(-1, result);
    }

    @Test
    public void testMinimumEdgesCase() {
        Solution subject = new Solution();
        int n = 2;
        int[][] edges = {
            {3,1,2}
        };
        int result = subject.maxNumEdgesToRemove(n, edges);
        assertEquals(0, result);
    }
}
